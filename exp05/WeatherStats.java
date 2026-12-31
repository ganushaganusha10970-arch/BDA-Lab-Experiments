import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class WeatherStats {

    public static class WeatherMapper
            extends Mapper<LongWritable, Text, Text, Text> {

        private final Text year = new Text();
        private final Text reading = new Text();

        @Override
        protected void map(LongWritable key, Text value, Context context)
                throws IOException, InterruptedException {

            String line = value.toString();

            if (line.startsWith("date")) {
                return;
            }

            String[] f = line.split(",");

            if (f.length < 6) {
                return;
            }

            year.set(f[0].substring(0, 4));
            reading.set(f[2] + "," + f[3] + "," + f[1]);

            context.write(year, reading);
        }
    }

    public static class WeatherReducer
            extends Reducer<Text, Text, Text, Text> {

        @Override
        protected void reduce(Text key, Iterable<Text> values, Context context)
                throws IOException, InterruptedException {

            double max = Double.NEGATIVE_INFINITY;
            double min = Double.POSITIVE_INFINITY;
            double rain = 0;
            int days = 0;

            for (Text v : values) {
                String[] p = v.toString().split(",");

                max = Math.max(max, Double.parseDouble(p[0]));
                min = Math.min(min, Double.parseDouble(p[1]));
                rain += Double.parseDouble(p[2]);
                days++;
            }

            context.write(key, new Text(String.format(
                    "days=%d max=%.1f C min=%.1f C rain=%.1f mm",
                    days, max, min, rain)));
        }
    }

    public static void main(String[] args) throws Exception {

        if (args.length != 2) {
            System.err.println("Usage: WeatherStats <input path> <output path>");
            System.exit(2);
        }

        Job job = Job.getInstance(new Configuration(), "WeatherStats");

        job.setJarByClass(WeatherStats.class);
        job.setMapperClass(WeatherMapper.class);
        job.setReducerClass(WeatherReducer.class);

        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(Text.class);

        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
