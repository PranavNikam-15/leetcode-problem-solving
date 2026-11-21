<h2><a href="https://leetcode.com/problems/calculate-special-bonus/">1873. Calculate Special Bonus</a></h2><img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' /><hr><div><p>Table: <code>Employees</code></p>

<pre>
+-------------+---------+
| Column Name | Type    |
+-------------+---------+
| employee_id | int     |
| name        | varchar |
| salary      | int     |
+-------------+---------+
employee_id is the primary key (column with unique values) for this table.
Each row of this table indicates the employee ID, employee name, and salary.
</pre>

<p>Write a solution to calculate the bonus of each employee. The bonus of an employee is 100% of their salary if the employee ID is <strong>an odd number</strong> and <strong>the employee's name does not start with the character</strong> 'M'. Otherwise, the bonus is 0.</p>

<p>Return the result table ordered by <code>employee_id</code>.</p>

<p>The result format is in the following example.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
Employees table:
+-------------+---------+--------+
| employee_id | name    | salary |
+-------------+---------+--------+
| 2           | Meir    | 3000   |
| 3           | Michael | 3800   |
| 7           | Addilyn | 7400   |
| 8           | Juan    | 6100   |
| 9           | Kannon  | 7700   |
+-------------+---------+--------+
<strong>Output:</strong>
+-------------+-------+
| employee_id | bonus |
+-------------+-------+
| 2           | 0     |
| 3           | 0     |
| 7           | 7400  |
| 8           | 0     |
| 9           | 7700  |
+-------------+-------+
<strong>Explanation:</strong>
The employees with IDs 2 and 8 are even, so their bonuses are 0.
The employee with ID 3 has a name starting with 'M', so their bonus is 0.
The employees with IDs 7 and 9 have odd IDs and names that do not start with 'M', so their bonuses are equal to their salaries.
</pre>
</div>
