import java.io.IOException;
import java.io.DataInput;
import java.io.DataOutput;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.io.Writable;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class SalesByCategory {

    public static class SaleWritable implements Writable {
        private int units;
        private long revenue;

        public SaleWritable() { }

        public void set(int units, long revenue) {
            this.units = units;
            this.revenue = revenue;
        }

        public int getUnits() {
            return units;
        }

        public long getRevenue() {
            return revenue;
        }

        @Override
        public void write(DataOutput out) throws IOException {
            out.writeInt(units);
            out.writeLong(revenue);
        }

        @Override
        public void readFields(DataInput in) throws IOException {
            units = in.readInt();
            revenue = in.readLong();
        }

        @Override
        public String toString() {
            return "units=" + units + "\trevenue=" + revenue;
        }
    }

    public static class SalesMapper
            extends Mapper<LongWritable, Text, Text, SaleWritable> {

        private final Text category = new Text();
        private final SaleWritable sale = new SaleWritable();

        @Override
        protected void map(LongWritable key, Text value, Context context)
                throws IOException, InterruptedException {

            String[] f = value.toString().split(",");

            if (f.length != 7) {
                return;
            }

            int qty = Integer.parseInt(f[4].trim());
            long price = Long.parseLong(f[5].trim());

            category.set(f[2].trim());
            sale.set(qty, qty * price);

            context.write(category, sale);
        }
    }

    public static class SalesReducer
            extends Reducer<Text, SaleWritable, Text, SaleWritable> {

        private final SaleWritable total = new SaleWritable();

        @Override
        protected void reduce(Text key, Iterable<SaleWritable> values,
                              Context context)
                throws IOException, InterruptedException {

            int units = 0;
            long revenue = 0;

            for (SaleWritable s : values) {
                units += s.getUnits();
                revenue += s.getRevenue();
            }

            total.set(units, revenue);
            context.write(key, total);
        }
    }

    public static void main(String[] args) throws Exception {

        if (args.length != 2) {
            System.err.println(
                "Usage: SalesByCategory <input path> <output path>");
            System.exit(2);
        }

        Job job = Job.getInstance(
            new Configuration(), "SalesByCategory");

        job.setJarByClass(SalesByCategory.class);
        job.setMapperClass(SalesMapper.class);
        job.setCombinerClass(SalesReducer.class);
        job.setReducerClass(SalesReducer.class);

        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(SaleWritable.class);

        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
