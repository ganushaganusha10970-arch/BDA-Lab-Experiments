# BIG DATA ANALYTICS LABORATORY
# EXPERIMENT 01
## HDFS FILE OPERATIONS USING COMMAND LINE INTERFACE

**Student Name:** G. Anusha  
**Register Number:** 1953260010  
**Course:** Big Data Analytics  
**Experiment Number:** 01  
**Operating System:** Ubuntu 22.04.5 LTS  
**Java:** OpenJDK 8 (1.8.0_514)  
**Hadoop:** Apache Hadoop 2.10.2  

---

## 1. AIM

To perform basic file-management operations in Hadoop Distributed File System (HDFS) using the Hadoop command-line interface, including directory creation, file uploading, listing, reading, copying, renaming, downloading, comparison and deletion.

## 2. OBJECTIVES

- Understand the basic architecture and functioning of HDFS.
- Create directories in the HDFS namespace.
- Upload and retrieve files.
- Read and list files stored in HDFS.
- Perform file-copying and renaming operations.
- Verify file integrity using the Linux diff command.
- Delete temporary files and directories.

## 3. SOFTWARE REQUIREMENTS

| Software | Version |
|---|---|
| Ubuntu | 22.04.5 LTS |
| Java | OpenJDK 8 |
| Apache Hadoop | 2.10.2 |
| OpenSSH Server | Installed |
| GNU Nano | 6.2 |
| Environment | Windows Subsystem for Linux 2 |

## 4. THEORY

Hadoop Distributed File System (HDFS) is a distributed storage system designed to store large datasets across multiple machines. It is a core component of the Apache Hadoop ecosystem.

HDFS uses a master-worker architecture:

- **NameNode:** Maintains filesystem metadata, directory structures and file block locations.
- **DataNode:** Stores the actual data blocks.
- **SecondaryNameNode:** Periodically creates checkpoints of NameNode metadata.

The Hadoop command-line interface provides commands for managing files and directories in HDFS.

### Important HDFS Commands

| Command | Purpose |
|---|---|
| `-mkdir` | Creates an HDFS directory |
| `-put` | Uploads a local file |
| `-ls` | Lists files and directories |
| `-cat` | Displays file contents |
| `-cp` | Copies files within HDFS |
| `-mv` | Moves or renames files |
| `-get` | Downloads a file |
| `-rm` | Deletes a file |
| `-rm -r` | Deletes a directory recursively |

## 5. DATASET DESCRIPTION

**Dataset:** Employee Dataset  
**File:** employees.csv  
**Records:** 10  
**Attributes:** 5

The dataset contains employee ID, employee name, department, salary and city.

| Employee ID | Employee Name | Department | Salary | City |
|---|---|---|---:|---|
| 101 | Arun Kumar | IT | 55000 | Chennai |
| 102 | Priya Sharma | HR | 42000 | Bengaluru |
| 103 | Karthik Raja | IT | 68000 | Chennai |
| 104 | Meena Devi | Finance | 51000 | Coimbatore |
| 105 | Rahul Verma | Sales | 39000 | Hyderabad |
| 106 | Divya Lakshmi | IT | 72000 | Bengaluru |
| 107 | Suresh Babu | Finance | 61000 | Chennai |
| 108 | Anitha Raj | HR | 46000 | Madurai |
| 109 | Vignesh Mohan | Sales | 45000 | Chennai |
| 110 | Kavya Nair | IT | 59000 | Hyderabad |


## 6. PROCEDURE AND IMPLEMENTATION

### Step 1: Create the local working directory

    mkdir -p ~/bdlab/exp01
    cd ~/bdlab/exp01
    nano employees.csv

The employee dataset was entered and saved using GNU Nano.

### Step 2: Create the HDFS user directory

    hdfs dfs -mkdir -p /user/$USER
    hdfs dfs -ls /user

### Step 3: Create the HDFS input directory

    hdfs dfs -mkdir -p /user/anusha/exp01/input

### Step 4: Upload the employee dataset

    hdfs dfs -put employees.csv /user/anusha/exp01/input/

### Step 5: List the uploaded file

    hdfs dfs -ls /user/anusha/exp01/input

**Observation:** employees.csv was listed successfully with a file size of 360 bytes.

### Step 6: Read the file directly from HDFS

    hdfs dfs -cat /user/anusha/exp01/input/employees.csv

All 10 employee records were displayed successfully.

### Step 7: Create a backup directory

    hdfs dfs -mkdir -p /user/anusha/exp01/backup

### Step 8: Copy the employee file within HDFS

    hdfs dfs -cp /user/anusha/exp01/input/employees.csv /user/anusha/exp01/backup/emp_copy.csv

The copied file was verified using:

    hdfs dfs -ls /user/anusha/exp01/backup

### Step 9: Rename the copied file

    hdfs dfs -mv /user/anusha/exp01/backup/emp_copy.csv /user/anusha/exp01/backup/emp_2026.csv

The file was successfully renamed to emp_2026.csv.

### Step 10: Download the renamed file

    cd ~/bdlab/exp01
    hdfs dfs -get /user/anusha/exp01/backup/emp_2026.csv downloaded.csv

### Step 11: Compare the original and downloaded files

    diff employees.csv downloaded.csv && echo "Files are identical"

Observed output:

    Files are identical

The comparison confirmed that both files contained identical data.

### Step 12: Delete the backup file

    hdfs dfs -rm /user/anusha/exp01/backup/emp_2026.csv

The temporary backup file was successfully deleted.

### Step 13: Delete the backup directory

    hdfs dfs -rm -r /user/anusha/exp01/backup

The backup directory was successfully removed.

### Step 14: Verify the final HDFS directory structure

    hdfs dfs -ls -R /user/anusha/exp01

The final listing confirmed that the input directory and original employees.csv file remained in HDFS.

## 7. OBSERVATIONS

| Operation | Actual Observation | Status |
|---|---|---|
| Dataset creation | 10 employee records created | Successful |
| HDFS directory creation | Input directory created | Successful |
| File upload | 360-byte CSV uploaded | Successful |
| File listing | employees.csv listed in HDFS | Successful |
| File reading | All 10 records displayed | Successful |
| File copying | Backup copy created | Successful |
| File renaming | Renamed to emp_2026.csv | Successful |
| File downloading | File downloaded locally | Successful |
| File comparison | Both files were identical | Successful |
| Backup deletion | Temporary file deleted | Successful |
| Directory deletion | Backup directory removed | Successful |

## 8. RESULT

The basic file-management operations in Hadoop Distributed File System were successfully performed using the Hadoop command-line interface.

The employee dataset was created, uploaded, listed, read, copied, renamed and downloaded. File integrity was verified using the Linux diff command, which confirmed that the original and downloaded files were identical. The temporary backup file and directory were deleted while preserving the original input file in HDFS.

## 9. CONCLUSION

This experiment demonstrated the practical use of HDFS for distributed file management. The successful execution of the file operations provided an understanding of HDFS directory structures, data transfer, file integrity verification and storage management.

## 10. VIVA QUESTIONS AND ANSWERS

**1. What is HDFS?**

HDFS is a distributed file system used by Hadoop to store large datasets across multiple machines.

**2. What is the role of the NameNode?**

The NameNode manages filesystem metadata, directory structures and data block locations.

**3. What is the role of a DataNode?**

A DataNode stores the actual data blocks in the Hadoop cluster.

**4. What is the purpose of the -put command?**

It uploads a local file into HDFS.

**5. What is the difference between -put and -get?**

The -put command uploads files to HDFS, whereas -get downloads files from HDFS to the local filesystem.

**6. What is the purpose of the -cp command?**

It creates a copy of a file within HDFS.

**7. What is the purpose of the -mv command?**

It moves or renames files within HDFS.

**8. Why was the diff command used?**

It compares two files to determine whether their contents are identical.

**9. What is the purpose of the SecondaryNameNode?**

It periodically creates checkpoints of the NameNode metadata.

**10. What is the HDFS replication factor?**

It specifies the number of copies of each data block maintained by HDFS. In this single-node laboratory setup, the replication factor was configured as 1.

---

**EXPERIMENT 01 — COMPLETED**

## 11. EXPERIMENT QUESTION AND OUTPUT EVIDENCE

**Question:** Perform basic file-management operations in HDFS using Hadoop command-line interface, including directory creation, file uploading, listing, reading, copying, renaming, downloading, comparison and deletion.

### Output Evidence

The following files contain the actual execution outputs:

- [HDFS File Contents](outputs/hdfs-file-content.txt)
- [HDFS Verification](outputs/hdfs-verification.txt)
- [HDFS Copy Output](outputs/hdfs-copy-output.txt)
- [HDFS Remaining Operations](outputs/hdfs-remaining-operations.txt)
- [Downloaded Dataset](outputs/emp_2026_downloaded.csv)

**Verification:** All 10 employee records were retained, and the original and downloaded CSV files were identical.
