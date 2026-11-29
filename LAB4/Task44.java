package LAB4;
import java.util.Scanner;

public class Task44 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter an operator (+, -, *, /): ");
        char operator = input.next().charAt(0);

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        switch (operator) {

            case '+':
                System.out.println("Answer: " + (num1 + num2));
                break;

            case '-':
                System.out.println("Answer: " + (num1 - num2));
                break;

            case '*':
                System.out.println("Answer: " + (num1 * num2));
                break;

            case '/':
                if (num2 != 0) {
                    System.out.println("Answer: " + (num1 / num2));
                } else {
                    System.out.println("Error! Division by zero is not allowed.");
                }
                break;

            default:
                System.out.println("Error! Unknown operator.");
        }

        input.close();
    }
}