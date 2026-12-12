-- Use a separate practice database, because the next two lines delete old tables
DROP TABLE IF EXISTS marks; -- Remove the old marks table so we can start fresh
DROP TABLE IF EXISTS students; -- Remove the old students table so we can start fresh

-- 1. CREATE TABLE: make empty tables
CREATE TABLE students ( -- Make a table for students
    id INT PRIMARY KEY, -- A unique number for each student
    name VARCHAR(50) NOT NULL, -- The name, which cannot be empty (NULL)
    city VARCHAR(50) -- The city where the student lives
); -- End of students table

CREATE TABLE marks ( -- Make a table for marks
    id INT PRIMARY KEY, -- A unique number for each marks row
    student_id INT, -- Tells us which student this mark belongs to
    subject VARCHAR(50), -- The subject name
    score INT, -- The marks scored
    FOREIGN KEY (student_id) REFERENCES students(id) -- Links to the id in students
); -- End of marks table

-- 2. INSERT: put rows into the tables
INSERT INTO students (id, name, city) VALUES -- Add rows to students
    (1, 'Asha', 'Hyderabad'), -- First student
    (2, 'Ravi', 'Chennai'), -- Second student
    (3, 'Kiran', 'Hyderabad'), -- Third student
    (4, 'Meena', 'Pune'); -- Fourth student, who has no marks yet

INSERT INTO marks (id, student_id, subject, score) VALUES -- Add rows to marks
    (1, 1, 'Java', 90), -- Asha got 90 in Java
    (2, 1, 'SQL', 80), -- Asha got 80 in SQL
    (3, 2, 'Java', 70), -- Ravi got 70 in Java
    (4, 2, 'SQL', 60), -- Ravi got 60 in SQL
    (5, 3, 'Java', 40), -- Kiran got 40 in Java
    (6, 3, 'SQL', 50); -- Kiran got 50 in SQL

-- 3. SELECT: read data
SELECT * FROM students; -- Show all columns of all students
SELECT name, city FROM students; -- Show only the name and city columns

-- 4. WHERE: keep only the rows that match
SELECT name FROM students WHERE city = 'Hyderabad'; -- Students who live in Hyderabad
SELECT * FROM marks WHERE subject = 'Java' AND score >= 60; -- Java marks of 60 or more

-- 5. ORDER BY: sort the rows
SELECT name FROM students ORDER BY name ASC; -- Names from A to Z
SELECT * FROM marks ORDER BY score DESC; -- Highest score first

-- 6. INNER JOIN: show only students who have marks
SELECT s.name, m.subject, m.score -- Pick columns from both tables
FROM students s -- Use the short name s for students
INNER JOIN marks m ON s.id = m.student_id -- Match each student with their marks
ORDER BY s.name, m.subject; -- Sort by name, then by subject

-- 7. LEFT JOIN: show all students, even those with no marks
SELECT s.name, m.subject, m.score -- Pick columns from both tables
FROM students s -- Keep every row from this left table
LEFT JOIN marks m ON s.id = m.student_id -- Meena gets NULL because she has no marks
ORDER BY s.name, m.subject; -- Sort by name, then by subject

-- 8. GROUP BY: make groups and calculate for each group
SELECT city, COUNT(*) AS total_students -- Show the city and how many students it has
FROM students -- Read from the students table
GROUP BY city -- Make one group for each city
ORDER BY city; -- Sort by city name

-- 9. Everything together: students with an average of 60 or more
SELECT s.name, AVG(m.score) AS average_score -- Show the name and average score
FROM students s -- Start with students
INNER JOIN marks m ON s.id = m.student_id -- Add the marks of each student
GROUP BY s.id, s.name -- Make one group for each student
HAVING AVG(m.score) >= 60 -- Keep only groups with an average of 60 or more
ORDER BY average_score DESC; -- Highest average first
