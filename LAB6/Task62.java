class Student {
    private String name;
    private String matricNo;
    private double score;

    Student(String name, String matricNo, double score) {
        this.name = name;
        this.matricNo = matricNo;
        this.score = score;
    }

    public String toString() {
        return "Name: " + name +
               ", Matric No: " + matricNo +
               ", Score: " + score;
    }
}

public class Task62 {
    public static void main(String[] args) {

        Student s1 = new Student("John", "CSC001", 85);
        Student s2 = new Student("Mary", "CSC002", 90);
        Student s3 = new Student("David", "CSC003", 75);
        Student s4 = new Student("James", "CSC004", 80);
        Student s5 = new Student("Grace", "CSC005", 95);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
    }
}