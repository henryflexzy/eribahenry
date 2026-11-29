package LAB3;
import java.util.Scanner;

public class Task33wrong {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        System.out.print("Enter your full name: ");
        String name = input.nextLine();

        System.out.println("Age: " + age);
        System.out.println("Name: " + name);

        input.close();
    }
}