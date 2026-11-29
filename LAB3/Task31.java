package LAB3;
import java.util.Scanner;

public class Task31 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();

        System.out.println("Welcome, " + lastName + ", " + firstName);

        input.close();
    }
}