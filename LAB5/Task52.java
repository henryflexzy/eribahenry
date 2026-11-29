package LAB5;
import java.util.Scanner;

public class Task52 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int mark;
        int count = 0;
        int sum = 0;

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        System.out.println("Enter marks (-1 to stop):");

        while (true) {

            System.out.print("Enter mark: ");
            mark = input.nextInt();

            if (mark == -1) {
                break;
            }

            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark! Enter 0 to 100.");
                continue;
            }

            sum += mark;
            count++;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        if (count > 0) {

            double average = (double) sum / count;

            System.out.println("\nRESULTS");
            System.out.println("Count: " + count);
            System.out.println("Sum: " + sum);
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Highest: " + highest);
            System.out.println("Lowest: " + lowest);

        } else {

            System.out.println("No marks were entered.");
        }

        input.close();
    }
}