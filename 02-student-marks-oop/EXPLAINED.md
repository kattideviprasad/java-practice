# 02 - Student Marks (OOP)

## What it does
It stores each student's name and marks in a `Student` object.
Then it prints the total, average and grade of every student.

## Real-life example
A school report card. Every card has the same layout (the class),
but each student has their own card with their own marks (the object).

## How to run
```
cd 02-student-marks-oop
javac Main.java
java Main
```

Expected output:
```
STUDENT REPORT
Name: Asha
Total: 270
Average: 90.00
Grade: A
--------------
Name: Ravi
Total: 225
Average: 75.00
Grade: B
--------------
Name: Kiran
Total: 125
Average: 41.67
Grade: Fail
--------------
```

## Block-by-block explanation
1. **`private String name; private int[] marks;`**: the data of each student.
   `private` means only the `Student` class can use it directly.
2. **Constructor**: runs when we write `new Student(...)`. `this.name` is the object's
   variable, and `name` is the value passed in.
3. **`getName`**: lets `Main` read the private name.
4. **`getTotal`**: goes through the marks with a for-each loop and adds them.
5. **`getAverage`**: divides total by number of subjects. `(double)` keeps the decimal part.
   The `if` avoids dividing by zero when there are no marks.
6. **`getGrade`**: checks the highest limit first: 90 is A, 75 is B, 50 is C, below 50 is Fail.
7. **`Student[] students`**: an array where each item is a `Student` object.
8. **Loop in `main`**: prints the report. In `printf`, `%.2f` means 2 decimals and `%n` means new line.

## Interview questions
**1. What is the difference between a class and an object?**
A class is a blueprint. An object is a real thing made from it with `new`.
Here `Student` is the class, and Asha, Ravi and Kiran are three objects.

**2. What is a constructor?**
A special block that sets up a new object. It has the same name as the class and no
return type. Java calls it when we use `new`.

**3. Why do we write `(double)` in the average?**
In Java, `int / int` gives an `int`, so 125 / 3 becomes 41. Changing the total to
`double` first gives 41.67 (when shown with 2 decimals).
