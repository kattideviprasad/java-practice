# 05 - SQL Practice

## What it does
It creates two tables, `students` and `marks`, adds sample rows,
and shows the most common SQL queries on them.

## Real-life example
A school office has two registers: one for student details and one for marks.
The student number connects them. A JOIN is like opening both registers
and matching the rows by student number.

## How to run
The file starts by deleting any old `students` and `marks` tables,
so always use a separate practice database.

**MySQL** (each command asks for your password):
```
cd 05-sql-practice
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS java_practice"
mysql -u root -p -t java_practice -e "source practice.sql"
```

**SQLite**:
```
cd 05-sql-practice
sqlite3 ":memory:" ".read practice.sql"
```
`:memory:` means the database disappears when the command ends, so no file is left behind.

Expected result of the last query (the number of decimals depends on the database):

| name | average_score |
|------|---------------|
| Asha | 85 |
| Ravi | 65 |

## Block-by-block explanation
1. **DROP TABLE IF EXISTS**: lets us run the file many times. `marks` is deleted first
   because it depends on `students`.
2. **CREATE TABLE**: `PRIMARY KEY` gives each row a unique id.
   `FOREIGN KEY` connects `marks.student_id` to `students.id`.
3. **INSERT**: adds 4 students and 6 marks. Meena has no marks on purpose.
4. **SELECT**: `*` means all columns. We can also name only the columns we need.
5. **WHERE**: keeps only matching rows, such as students from Hyderabad.
6. **ORDER BY**: sorts rows. `ASC` is low to high, `DESC` is high to low.
7. **INNER JOIN**: shows only students who have marks (6 rows, no Meena).
8. **LEFT JOIN**: shows all students (7 rows). Meena appears with `NULL` marks.
9. **GROUP BY**: makes one row per group. Result: Chennai 1, Hyderabad 2, Pune 1.
10. **Last query**: joins, groups by student, keeps averages of 60 or more, then sorts.
    Kiran's average is 45, so Kiran is not shown.

## Interview questions
**1. What is the difference between `WHERE` and `HAVING`?**
`WHERE` filters rows before grouping. `HAVING` filters groups after `GROUP BY`.
That is why we use `HAVING` with `AVG(m.score)`.

**2. What is the difference between `INNER JOIN` and `LEFT JOIN`?**
`INNER JOIN` gives only rows that match in both tables. `LEFT JOIN` gives all rows
from the left table, with `NULL` where the right table has no match.

**3. What is the difference between a primary key and a foreign key?**
A primary key uniquely identifies a row in its own table and cannot be NULL.
A foreign key points to a key in another table, and its values can repeat.
