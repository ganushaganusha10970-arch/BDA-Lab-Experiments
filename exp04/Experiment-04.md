# BIG DATA ANALYTICS LABORATORY

## EXPERIMENT 04
# FILE ACCESS USING THE WEBHDFS REST API

**Student:** G. Anusha  
**Register Number:** 1953260010  
**Course:** Big Data Analytics  
**Operating System:** Ubuntu 22.04.5 LTS  
**Hadoop:** Apache Hadoop 2.10.2  
**Interface:** WebHDFS REST API using curl

## 1. AIM
To create, read, inspect, rename and delete HDFS files over HTTP using the WebHDFS REST API.

## 2. OBJECTIVES
- Create an HDFS directory using HTTP PUT.
- Upload a local file through the WebHDFS CREATE operation.
- Read file contents using OPEN.
- Retrieve file metadata using GETFILESTATUS.
- Rename a file using RENAME.
- Delete an HDFS directory using DELETE.

## 3. SOFTWARE REQUIREMENTS
Ubuntu, Apache Hadoop 2.10.2, HDFS, WebHDFS and curl.

## 4. THEORY
WebHDFS exposes Hadoop Distributed File System operations through HTTP REST APIs. It allows applications to access HDFS without directly using Hadoop Java libraries.

GET is used for reading and listing, PUT for directory creation and file creation or renaming, and DELETE for removal. File creation uses a NameNode redirect so that data can be transferred to a DataNode.

## 5. SAMPLE INPUT

**File:** city.txt

Chennai
Coimbatore
Madurai

## 6. PROCEDURE AND IMPLEMENTATION

1. Created city.txt in the local experiment directory.
2. Created the HDFS directory through the MKDIRS operation.
3. Requested file creation through the CREATE operation and followed the NameNode redirect.
4. Uploaded city.txt to HDFS.
5. Read the file using OPEN.
6. Retrieved metadata using GETFILESTATUS.
7. Renamed city.txt to cities.txt using RENAME.
8. Verified the renamed file using the HDFS directory listing.
9. Deleted the HDFS directory using DELETE with recursive=true.
10. Verified that the directory no longer existed.

## 7. IMPORTANT WEBHDFS OPERATIONS

| Operation | HTTP method | WebHDFS operation |
|---|---|---|
| Create directory | PUT | MKDIRS |
| Create file | PUT | CREATE |
| Read file | GET | OPEN |
| Inspect metadata | GET | GETFILESTATUS |
| Rename file | PUT | RENAME |
| Delete directory | DELETE | DELETE |

## 8. OBSERVATIONS

- WebHDFS was enabled successfully.
- NameNode HTTP endpoint responded with HTTP 200 OK.
- File status reported a length of 27 bytes.
- File permission reported as 755.
- Replication factor was 1.
- File rename returned {"boolean":true}.
- The renamed file appeared in the HDFS directory listing.
- Directory deletion returned {"boolean":true}.
- Final verification confirmed successful deletion.

## 9. RESULT
The HDFS file was created, read, inspected, renamed and deleted successfully through the WebHDFS REST API.

## 10. CONCLUSION
This experiment demonstrated HTTP-based interaction with HDFS using WebHDFS, including file transfer, metadata retrieval, renaming and deletion.

## 11. OUTPUT EVIDENCE
Actual terminal execution output: outputs/experiment-04-outputs.txt

Sample input file: city.txt

## 12. VIVA QUESTIONS

**1. Why does CREATE need two requests?**

The NameNode redirects the client to a DataNode so that file data is transferred directly to the DataNode.

**2. Which HTTP method is used to read a file?**

GET.

**3. What does GETFILESTATUS return?**

File metadata such as length, permissions, owner and replication.

**4. Which WebHDFS operation renames a file?**

RENAME.
