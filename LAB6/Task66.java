class Student {
    String name;
    double score;

    Student(String name, double score) {
        this.name = name;
        this.score = score;
    }
}

public class Task66 {
    public static void main(String[] args) {

        // Create an array of ten students
        Student[] students = {
            new Student("John", 75),
            new Student("Mary", 90),
            new Student("David", 85),
            new Student("James", 60),
            new Student("Grace", 95),
            new Student("Peter", 70),
            new Student("Sarah", 80),
            new Student("Paul", 65),
            new Student("Daniel", 88),
            new Student("Faith", 92)
        };

        double total = 0;

        // Assume the first student has the highest score
        Student highest = students[0];

        // Calculate total and highest score
        for (int i = 0; i < students.length; i++) {

            total += students[i].score;

            if (students[i].score > highest.score) {
                highest = students[i];
            }
        }

        // Calculate average
        double average = total / students.length;

        System.out.println("Student with Highest Score:");
        System.out.println("Name: " + highest.name);
        System.out.println("Score: " + highest.score);

        System.out.println("\nAverage Class Score: " + average);
    }
}