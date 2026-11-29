package LAB5;
import java.util.Scanner;

public class Task53 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = input.nextInt();

        if (n < 0 || n > 20) {

            System.out.println("Enter a number between 0 and 20.");

        } else {

            // Calculate factorial
            long factorial = 1;

            for (int i = 1; i <= n; i++) {

                factorial = factorial * i;
            }

            // Calculate 2 raised to power n
            long power = 1;

            for (int i = 1; i <= n; i++) {

                power = power * 2;
            }

            System.out.println(n + "! = " + factorial);

            System.out.println("2 raised to power " + n + " = " + power);
        }

        input.close();
    }
}