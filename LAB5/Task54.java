package LAB5;
import java.util.Scanner;

public class Task54 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.println("\nMultiplication Table of " + number);

        System.out.println("----------------------");

        for (int i = 1; i <= 12; i++) {

            System.out.printf("%d x %d = %d%n",
                    number, i, number * i);
        }

        input.close();
    }
}