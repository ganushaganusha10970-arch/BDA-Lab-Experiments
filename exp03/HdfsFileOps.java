import java.io.BufferedReader;
import java.io.InputStreamReader;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FSDataInputStream;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.fs.FileStatus;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

public class HdfsFileOps {
    public static void main(String[] args) throws Exception {

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path dir = new Path("/user/anusha/exp03");
        Path file = new Path(dir, "message.txt");

        System.out.println("Directory created : " + fs.mkdirs(dir));

        try (FSDataOutputStream out = fs.create(file, true)) {
            out.writeBytes("Welcome to the Big Data laboratory\n");
            out.writeBytes("This file was written with the HDFS Java API\n");
        }

        System.out.println("File written      : " + file);

        System.out.println("---- File contents ----");

        try (FSDataInputStream in = fs.open(file);
             BufferedReader br =
                 new BufferedReader(new InputStreamReader(in))) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }

        System.out.println("---- File status ----");

        for (FileStatus st : fs.listStatus(dir)) {
            System.out.println("Name          : " + st.getPath().getName());
            System.out.println("Length        : " + st.getLen() + " bytes");
            System.out.println("Block size    : " + st.getBlockSize());
            System.out.println("Replication   : " + st.getReplication());
            System.out.println("Owner         : " + st.getOwner());
        }

        System.out.println("File deleted  : " + fs.delete(file, false));
        System.out.println("Still exists  : " + fs.exists(file));

        fs.close();
    }
}
