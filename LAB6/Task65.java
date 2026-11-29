class Student {
    String name;

    // Static counter
    static int count = 0;

    Student(String name) {
        this.name = name;
        count++;
    }

    public void display() {
        System.out.println("Student Name: " + name);
    }

    public static void showCount() {
        System.out.println("Total Students Created: " + count);
    }
}

public class Task65 {
    public static void main(String[] args) {

        Student s1 = new Student("John");
        Student s2 = new Student("Mary");
        Student s3 = new Student("David");
        Student s4 = new Student("James");
        Student s5 = new Student("Grace");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        // Print total objects
        Student.showCount();
    }
}