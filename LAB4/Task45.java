package LAB4;
import java.util.Scanner;

public class Task45 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first side: ");
        double a = input.nextDouble();

        System.out.print("Enter second side: ");
        double b = input.nextDouble();

        System.out.print("Enter third side: ");
        double c = input.nextDouble();

        // Check whether the sides form a triangle
        if (a <= 0 || b <= 0 || c <= 0) {

            System.out.println("Invalid side length.");

        } else if (a + b > c && a + c > b && b + c > a) {

            if (a == b && b == c) {

                System.out.println("Equilateral Triangle");

            } else if (a == b || a == c || b == c) {

                System.out.println("Isosceles Triangle");

            } else {

                System.out.println("Scalene Triangle");
            }

        } else {

            System.out.println("The sides do not form a triangle.");
        }

        input.close();
    }
}