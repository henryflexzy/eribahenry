package LAB4;
import java.util.Scanner;

public class Task43 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = input.nextInt();

        System.out.print("Enter second number: ");
        int b = input.nextInt();

        System.out.print("Enter third number: ");
        int c = input.nextInt();

        int largest;

        if (a >= b && a >= c) {

            largest = a;

        } else if (b >= a && b >= c) {

            largest = b;

        } else {

            largest = c;
        }

        System.out.println("The largest number is: " + largest);

        input.close();
    }
}