# BIG DATA ANALYTICS LABORATORY

## EXPERIMENT 07
# DATA PROCESSING USING APACHE PIG LATIN

**Student:** G. Anusha  
**Register Number:** 1953260010  
**Course:** Big Data Analytics  
**Operating System:** Ubuntu 22.04.5 LTS  
**Java:** OpenJDK 8  
**Hadoop:** Apache Hadoop 2.10.2  
**Pig:** Apache Pig 0.17.0

## 1. AIM
To process employee records using Pig Latin and calculate department-wise employee count, average salary and maximum salary.

## 2. OBJECTIVES
- Load structured employee data using PigStorage.
- Filter employees based on salary.
- Select and sort employee records.
- Group employees by department.
- Calculate department-wise aggregate statistics.
- Execute Pig scripts in local and Hadoop MapReduce modes.

## 3. SOFTWARE REQUIREMENTS
Ubuntu, OpenJDK 8, Apache Hadoop 2.10.2 and Apache Pig 0.17.0.

## 4. THEORY
Apache Pig is a high-level data-processing platform that uses Pig Latin. It simplifies data analysis through operations such as LOAD, FILTER, FOREACH, ORDER, GROUP and STORE.

Pig translates Pig Latin scripts into execution plans that can run locally or through Hadoop MapReduce.

## 5. DATASET DESCRIPTION
File: employees.csv  
Records: 10  
Fields: Employee ID, Name, Department, Salary and City.

## 6. PROCEDURE
1. Created the employee dataset containing 10 records.
2. Installed Apache Pig 0.17.0.
3. Loaded the employee data using PigStorage.
4. Filtered employees earning above ₹55,000.
5. Selected employee name, department and salary.
6. Sorted the filtered employees by salary in descending order.
7. Grouped all employees by department.
8. Calculated employee count, average salary and maximum salary.
9. Stored the department summary.
10. Executed the script in local and Hadoop MapReduce modes.

## 7. IMPORTANT PIG LATIN OPERATIONS

| Operation | Purpose |
|---|---|
| LOAD | Read employee records |
| FILTER | Select qualifying employees |
| FOREACH | Project selected fields |
| ORDER | Sort records |
| GROUP | Group employees by department |
| COUNT | Calculate employee count |
| AVG | Calculate average salary |
| MAX | Find maximum salary |
| STORE | Save results |

## 8. OBSERVATIONS AND RESULTS

| Department | Employee Count | Average Salary (₹) | Maximum Salary (₹) |
|---|---:|---:|---:|
| IT | 4 | 63500 | 72000 |
| Finance | 2 | 56000 | 61000 |
| HR | 2 | 44000 | 46000 |
| Sales | 2 | 42000 | 45000 |

Both local and Hadoop MapReduce execution produced identical department summaries.

Hadoop MapReduce execution status: SUCCESS  
Pig version: 0.17.0  
MapReduce execution time: Approximately 3 minutes 52 seconds.

## 9. RESULT
The Pig Latin script successfully processed all 10 employee records and generated department-wise employee counts, average salaries and maximum salaries in both execution modes.

## 10. CONCLUSION
This experiment demonstrated high-level data processing and aggregation using Apache Pig, including execution through Hadoop MapReduce.

## 11. OUTPUT EVIDENCE
- `employees.csv` — Input dataset.
- `employee.pig` — Pig Latin script.
- `outputs/pig-local-output.txt` — Local execution log.
- `outputs/pig-mapreduce-retry.txt` — Hadoop execution log.
- `outputs/department-summary-local.txt` — Local results.
- `outputs/department-summary-mapreduce.txt` — HDFS results.
- `outputs/experiment-07-verification.txt` — Final verification.

## 12. VIVA QUESTIONS

**1. What is Apache Pig?**  
A high-level platform for analysing large datasets using Pig Latin.

**2. What is PigStorage?**  
A storage function used to load and store delimited data.

**3. What is the purpose of GROUP?**  
It groups records based on a common field.

**4. What is the difference between local and MapReduce modes?**  
Local mode executes on one machine, while MapReduce mode processes data using Hadoop.

**5. What does STORE do?**  
It saves the processed output to a specified location.
