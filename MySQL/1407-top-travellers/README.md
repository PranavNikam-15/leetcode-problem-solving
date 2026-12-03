<h2><a href="https://leetcode.com/problems/top-travellers">1407. Top Travellers</a></h2>
<img src='https://img.shields.io/badge/Difficulty-Easy-brightgreen' alt='Difficulty: Easy' />
<hr>

<p>Table: <code>Users</code></p>

<pre>
+---------------+---------+
| Column Name   | Type    |
+---------------+---------+
| id            | int     |
| name          | varchar |
+---------------+---------+
id is the column with unique values for this table.
This table contains information about the ID and name of a user.
</pre>

<p>Table: <code>Rides</code></p>

<pre>
+---------------+---------+
| Column Name   | Type    |
+---------------+---------+
| id            | int     |
| user_id       | int     |
| distance      | int     |
+---------------+---------+
id is the column with unique values for this table.
user_id is the foreign key (reference column) to the Users table.
This table contains information about the distance traveled by each user.
</pre>

<p>Write a solution to report the distance traveled by each user.</p>

<p>Return the result table ordered by <code>travelled_distance</code> in <strong>descending order</strong>, and by <code>name</code> in <strong>ascending order</strong> in case of a tie.</p>

<p>The result format is in the following example.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
Users table:
+------+-----------+
| id   | name      |
+------+-----------+
| 1    | Alice     |
| 2    | Bob       |
| 3    | Alex      |
| 4    | Donald    |
| 7    | Lee       |
| 13   | Jonathan  |
| 19   | Elvis     |
+------+-----------+

Rides table:
+------+---------+----------+
| id   | user_id | distance |
+------+---------+----------+
| 1    | 1       | 120      |
| 2    | 2       | 317      |
| 3    | 3       | 222      |
| 4    | 7       | 100      |
| 5    | 13      | 312      |
| 6    | 19      | 50       |
| 7    | 7       | 120      |
| 8    | 19      | 400      |
| 9    | 7       | 230      |
+------+---------+----------+

<strong>Output:</strong>
+----------+--------------------+
| name     | travelled_distance |
+----------+--------------------+
| Elvis    | 450                |
| Lee      | 450                |
| Bob      | 317                |
| Jonathan | 312                |
| Alex     | 222                |
| Alice    | 120                |
| Donald   | 0                  |
+----------+--------------------+

<strong>Explanation:</strong>
Elvis and Lee travelled 450 miles, Elvis travelled 50 + 400 miles and Lee travelled 100 + 120 + 230 miles.
Bob travelled 317 miles.
Jonathan travelled 312 miles.
Alex travelled 222 miles.
Alice travelled 120 miles.
Donald did not have any rides, so his travelled distance is 0.
</pre>
