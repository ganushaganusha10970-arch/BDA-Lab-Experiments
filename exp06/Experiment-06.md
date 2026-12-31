# BIG DATA ANALYTICS LABORATORY

## EXPERIMENT 06
# E-COMMERCE SALES ANALYSIS WITH A CUSTOM WRITABLE

**Student:** G. Anusha
**Register Number:** 1953260010
**Course:** Big Data Analytics
**Operating System:** Ubuntu 22.04.5 LTS
**Java:** OpenJDK 8
**Hadoop:** Apache Hadoop 2.10.2

## 1. AIM
To calculate the units sold and total revenue of each e-commerce product category using a custom Writable class in Hadoop MapReduce.

## 2. OBJECTIVES
- Process e-commerce sales records.
- Create a custom Writable value class.
- Calculate units and revenue for each order.
- Aggregate sales by product category.
- Use a combiner to perform local aggregation.

## 3. SOFTWARE REQUIREMENTS
Ubuntu, OpenJDK 8, Apache Hadoop 2.10.2 and HDFS.

## 4. THEORY
Hadoop Writable provides serialization for data transferred between MapReduce tasks. A custom Writable can store multiple fields in one value.

The SaleWritable class stores units and revenue. Its write() method serializes both fields, while readFields() reads them in the same order. The mapper emits category as the key and SaleWritable as the value. The reducer adds the units and revenue for each category. The same reducer is used as a combiner because the aggregation is additive.

## 5. DATASET DESCRIPTION
File: sales.csv
Records: 10
Fields: order_id, date, category, product, quantity, unit_price and city.

## 6. PROCEDURE
1. Created the sales.csv input dataset.
2. Implemented the SaleWritable custom value class.
3. Implemented the SalesMapper and SalesReducer classes.
4. Configured the reducer as the combiner.
5. Compiled SalesByCategory.java using the Hadoop classpath.
6. Created sales.jar.
7. Uploaded sales.csv to HDFS.
8. Executed the MapReduce job.
9. Retrieved the category-wise totals.

## 7. IMPLEMENTATION
Source file: SalesByCategory.java

Compilation:
javac -classpath "$(hadoop classpath)" -d classes SalesByCategory.java

JAR creation:
jar -cvf sales.jar -C classes .

Execution:
hadoop jar sales.jar SalesByCategory /user/anusha/exp06/input /user/anusha/exp06/output

## 8. OBSERVATIONS AND RESULTS

| Category | Units sold | Revenue (₹) |
|---|---:|---:|
| Books | 7 | 3700 |
| Electronics | 7 | 73696 |
| Fashion | 6 | 6994 |
| Grocery | 5 | 3510 |
| Total | 25 | 87900 |

Reducer output records: 4
Failed shuffles: 0

## 9. RESULT
The MapReduce program successfully calculated the total units sold and revenue for all four product categories using a custom Writable class.

## 10. CONCLUSION
This experiment demonstrated custom Writable serialization and category-wise sales aggregation using Hadoop MapReduce.

## 11. OUTPUT EVIDENCE
Execution log: outputs/experiment-06-outputs.txt

Category totals: outputs/category-totals.txt

Input dataset: sales.csv

Java source: SalesByCategory.java

## 12. VIVA QUESTIONS

**1. Why does a Writable need a no-argument constructor?**
Hadoop creates the object using reflection before calling readFields().

**2. What must a custom key class implement?**
WritableComparable.

**3. Why does Hadoop use Writable instead of Java serialization?**
Writable provides a more compact and efficient serialization format.

**4. Why can the reducer also be used as a combiner here?**
Because units and revenue can be added in stages without changing the final totals.
