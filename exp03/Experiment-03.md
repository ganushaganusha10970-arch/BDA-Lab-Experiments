# BIG DATA ANALYTICS LABORATORY

## EXPERIMENT 03
# FILE ACCESS USING THE HDFS JAVA API

**Student:** G. Anusha
**Register Number:** 1953260010
**Course:** Big Data Analytics
**Operating System:** Ubuntu 22.04.5 LTS
**Java:** OpenJDK 8
**Hadoop:** Apache Hadoop 2.10.2

## 1. AIM
To write a Java program that creates, writes, reads, inspects and deletes a file in HDFS through the FileSystem API.

## 2. OBJECTIVES
- Create an HDFS directory using Java.
- Write data into an HDFS file.
- Read the file contents.
- Inspect file metadata.
- Delete the file and verify its existence.

## 3. SOFTWARE REQUIREMENTS
Ubuntu, OpenJDK 8, Apache Hadoop 2.10.2 and HDFS.

## 4. THEORY
The Hadoop FileSystem API provides Java methods for accessing HDFS. FileSystem.get() obtains a connection to the configured file system. FSDataOutputStream writes data, FSDataInputStream reads data, and FileStatus provides file metadata.

## 5. SAMPLE INPUT
Welcome to the Big Data laboratory
This file was written with the HDFS Java API

## 6. PROCEDURE
1. Created HdfsFileOps.java.
2. Compiled the program using the Hadoop classpath.
3. Packaged the compiled class into hdfsops.jar.
4. Executed the program using the Hadoop JAR command.
5. Created, wrote and read the HDFS file.
6. Retrieved file metadata.
7. Deleted the file and checked its existence.

## 7. IMPLEMENTATION
**Source file:** HdfsFileOps.java

**Compilation:**
javac -classpath "$(hadoop classpath)" -d classes HdfsFileOps.java

**JAR creation:**
jar -cvf hdfsops.jar -C classes .

**Execution:**
hadoop jar hdfsops.jar HdfsFileOps

## 8. OBSERVATIONS

| Operation | Actual output |
|---|---|
| Directory creation | true |
| File writing | Successful |
| File reading | Both text lines displayed |
| File name | message.txt |
| File length | 80 bytes |
| Block size | 134217728 bytes |
| Replication | 1 |
| Owner | anusha |
| File deletion | true |
| Still exists | false |

## 9. RESULT
The Java program successfully created, wrote, read, inspected and deleted a file in HDFS using the Hadoop FileSystem API.

## 10. CONCLUSION
This experiment demonstrated programmatic HDFS file access through Java, including data handling, metadata inspection and file deletion.

## 11. OUTPUT EVIDENCE
Actual execution output: outputs/experiment-03-outputs.txt

Java source code: HdfsFileOps.java

Compiled application: hdfsops.jar

## 12. VIVA QUESTIONS

**1. Which class represents a file path in HDFS?**

org.apache.hadoop.fs.Path.

**2. What does the second argument of fs.delete() mean?**

It specifies recursive deletion. It must be true to delete a non-empty directory.
