package InterviewQuestions;

public class InterviewSQLQuestions {
/*
1. write the query for :Which emp_id got the max vantage point:
Approach 1:
SELECT emp_id
FROM employee
WHERE vantage_point = (SELECT MAX(vantage_point) FROM employee);

Approach 2:
SELECT emp_id
FROM employee
ORDER BY vantage_point DESC
FETCH FIRST 1 ROWS ONLY;
============================================================================================================
2. write the oracle query for fetch highest salary?
Query to get just the highest salary:
SELECT MAX(salary) AS highest_salary
FROM employee;

Query to get the employee(s) with highest salary:
SELECT emp_id, emp_name, salary
FROM employee
WHERE salary = (SELECT MAX(salary) FROM employee);

Without subquery (Oracle 12c and above):
SELECT emp_id, emp_name, salary
FROM employee
ORDER BY salary DESC
FETCH FIRST 1 ROWS ONLY;
============================================================================================================
3. 

	 
	 
	 
	 
	 
	 
	 */

}
