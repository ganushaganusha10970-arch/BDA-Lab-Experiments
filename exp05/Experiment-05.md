# BIG DATA ANALYTICS LABORATORY

## EXPERIMENT 05
# WEATHER DATA ANALYSIS USING MAPREDUCE

**Student:** G. Anusha
**Register Number:** 1953260010
**Course:** Big Data Analytics
**Operating System:** Ubuntu 22.04.5 LTS
**Java:** OpenJDK 8
**Hadoop:** Apache Hadoop 2.10.2

## 1. AIM
To calculate the yearly maximum temperature, minimum temperature and total rainfall using Hadoop MapReduce.

## 2. OBJECTIVES
- Process a real-world weather dataset.
- Extract the year from each weather record.
- Calculate yearly maximum and minimum temperatures.
- Calculate total annual rainfall.
- Execute the analysis using Hadoop MapReduce.

## 3. SOFTWARE REQUIREMENTS
Ubuntu, OpenJDK 8, Apache Hadoop 2.10.2 and Python 3.

## 4. THEORY
MapReduce is a distributed data-processing model. The Mapper extracts the year as the key and emits temperature and precipitation values. The Reducer groups records by year and calculates maximum temperature, minimum temperature and total rainfall.

## 5. DATASET DESCRIPTION
Dataset: Seattle Weather Dataset
Records: 1,461 daily observations
Period: 2012–2015
Columns: date, precipitation, temp_max, temp_min, wind and weather.

## 6. PROCEDURE
1. Obtained seattle-weather.csv using vega_datasets.
2. Verified the dataset contains 1,461 records and one header.
3. Created WeatherStats.java with Mapper and Reducer classes.
4. Compiled the Java program using the Hadoop classpath.
5. Packaged the compiled classes into weather.jar.
6. Uploaded the dataset to HDFS.
7. Executed the MapReduce job.
8. Retrieved the four yearly statistics from HDFS.

## 7. IMPLEMENTATION
Source file: WeatherStats.java

Compilation:
javac -classpath "$(hadoop classpath)" -d classes WeatherStats.java

JAR creation:
jar -cvf weather.jar -C classes .

Execution:
hadoop jar weather.jar WeatherStats /user/anusha/exp05/input /user/anusha/exp05/output

## 8. OBSERVATIONS AND RESULTS

| Year | Days | Maximum (°C) | Minimum (°C) | Rainfall (mm) |
|---|---:|---:|---:|---:|
| 2012 | 366 | 34.4 | -3.3 | 1226.0 |
| 2013 | 365 | 33.9 | -7.1 | 828.0 |
| 2014 | 365 | 35.6 | -6.0 | 1232.8 |
| 2015 | 365 | 35.0 | -3.8 | 1139.2 |

Total records processed: 1,461
Reducer output records: 4
Failed shuffles: 0

## 9. RESULT
The MapReduce program successfully calculated the yearly maximum temperature, minimum temperature and total rainfall for Seattle from 2012 to 2015.

## 10. CONCLUSION
This experiment demonstrated distributed weather-data analysis using Hadoop MapReduce and aggregation through Mapper and Reducer components.

## 11. OUTPUT EVIDENCE
Actual execution log: outputs/experiment-05-outputs.txt

Yearly results: outputs/yearly-weather-results.txt

Dataset verification: outputs/dataset-check.txt

## 12. VIVA QUESTIONS

**1. Why is year used as the MapReduce key?**
Records belonging to the same year are grouped by the reducer.

**2. How is the CSV header handled?**
The mapper skips lines beginning with date.

**3. What does the reducer calculate?**
Maximum temperature, minimum temperature and total rainfall.

**4. How many reduce operations occurred?**
Four, one for each year.
