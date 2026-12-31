-- Load employee data with schema
employees = LOAD 'employees.csv' USING PigStorage(',')
            AS (emp_id:int, name:chararray, dept:chararray,
                salary:int, city:chararray);

DESCRIBE employees;

-- Filter employees earning above 55000
high_paid = FILTER employees BY salary > 55000;
names = FOREACH high_paid GENERATE name, dept, salary;
sorted = ORDER names BY salary DESC;
DUMP sorted;

-- Group employees by department
by_dept = GROUP employees BY dept;

-- Calculate department statistics
summary = FOREACH by_dept GENERATE
          group AS dept,
          COUNT(employees) AS staff,
          AVG(employees.salary) AS avg_salary,
          MAX(employees.salary) AS max_salary;

-- Rank departments by average salary
ranked = ORDER summary BY avg_salary DESC;
DUMP ranked;

-- Store the department summary
STORE ranked INTO 'dept_summary' USING PigStorage(',');
