# BIG DATA ANALYTICS LABORATORY

## EXPERIMENT 02
# HDFS FILE MANAGEMENT: APPEND, MERGE, PERMISSIONS AND USAGE

**Student:** G. Anusha  
**Register Number:** 1953260010  
**Course:** Big Data Analytics  
**OS:** Ubuntu 22.04.5 LTS  
**Java:** OpenJDK 8  
**Hadoop:** 2.10.2  

## 1. AIM
To append and merge files in HDFS, change permissions, and inspect file size, count, statistics and checksum.

## 2. OBJECTIVES
- Upload files into HDFS.
- Append data to an existing file.
- Merge HDFS files into a local file.
- Change file permissions.
- Check disk usage, file count, statistics and checksum.

## 3. SOFTWARE REQUIREMENTS
Ubuntu, OpenJDK 8, Apache Hadoop 2.10.2 and HDFS.

## 4. THEORY
HDFS is a distributed storage system. It supports file operations, data appending, merging, permissions and storage inspection through Hadoop commands.

## 5. DATASET
jan.txt: Laptop,12; Mobile,30  
feb.txt: Laptop,15; Mobile,26  
extra.txt: Tablet,9

## 6. PROCEDURE
1. Created three local input files.
2. Created the HDFS directory and uploaded jan.txt and feb.txt.
3. Appended extra.txt to feb.txt.
4. Merged HDFS files into merged.txt.
5. Changed jan.txt permissions to 640.
6. Checked disk usage and file count.
7. Retrieved file statistics and checksum.
8. Verified file existence and displayed the last part of feb.txt.

## 7. OBSERVATIONS
- Two input files uploaded successfully.
- Tablet,9 was appended to feb.txt.
- Five records were merged into a local file.
- jan.txt permission was changed to 640.
- Total HDFS file content size was 49 bytes.
- File count: 1 directory and 2 files.
- feb.txt size: 29 bytes.
- Checksum generated and file existence verified.

## 8. RESULT
All HDFS append, merge, permission and file inspection operations were successfully executed.

## 9. CONCLUSION
The experiment demonstrated HDFS file management, permission control and storage verification.

## 10. OUTPUT EVIDENCE
See outputs/experiment-02-outputs.txt for the actual terminal execution output.

## 11. VIVA QUESTIONS
**1. What does -getmerge do?**  
Combines HDFS files into one local file.

**2. What does -count display?**  
Directory count, file count and content size in bytes.

**3. Why are checksums used?**  
To detect data corruption.

**4. What does chmod 640 mean?**  
Owner can read and write, group can read, and others have no permissions.
