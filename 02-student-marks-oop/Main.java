class Student { // A blueprint for making student objects
    private String name; // The name of the student
    private int[] marks; // The marks in each subject

    Student(String name, int[] marks) { // Constructor: runs when we make a new student
        this.name = name; // Save the given name in this object
        this.marks = marks; // Save the given marks in this object
    } // End of constructor

    String getName() { // Lets other classes read the name
        return name; // Give back the name
    } // End of getName method

    int getTotal() { // Adds up all the marks
        int total = 0; // Start the total from zero
        for (int mark : marks) { // Take each mark one by one
            total = total + mark; // Add it to the total
        } // End of for loop
        return total; // Give back the total
    } // End of getTotal method

    double getAverage() { // Finds the average mark
        if (marks.length == 0) { // Check if there are no marks
            return 0; // Avoid dividing by zero
        } // End of if
        return (double) getTotal() / marks.length; // Total divided by number of subjects
    } // End of getAverage method

    String getGrade() { // Finds the grade from the average
        double average = getAverage(); // Get the average first
        if (average >= 90) { // 90 or more
            return "A"; // Grade A
        } else if (average >= 75) { // 75 or more, but below 90
            return "B"; // Grade B
        } else if (average >= 50) { // 50 or more, but below 75
            return "C"; // Grade C
        } else { // Below 50
            return "Fail"; // The student failed
        } // End of if-else
    } // End of getGrade method
} // End of Student class

public class Main { // This class runs the program
    public static void main(String[] args) { // Java starts running from here
        Student[] students = { // An array that holds Student objects
            new Student("Asha", new int[] {90, 85, 95}), // First student
            new Student("Ravi", new int[] {70, 80, 75}), // Second student
            new Student("Kiran", new int[] {40, 35, 50}) // Third student
        }; // End of the array

        System.out.println("STUDENT REPORT"); // Print the heading
        for (Student student : students) { // Take each student one by one
            System.out.println("Name: " + student.getName()); // Print the name
            System.out.println("Total: " + student.getTotal()); // Print the total
            System.out.printf("Average: %.2f%n", student.getAverage()); // Print average with 2 decimals
            System.out.println("Grade: " + student.getGrade()); // Print the grade
            System.out.println("--------------"); // Print a line between students
        } // End of for loop
    } // End of main method
} // End of Main class
