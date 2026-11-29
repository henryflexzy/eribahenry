
import java.util.Scanner;

public class task81 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];
        int sum = 0;
        int max, min;
        double average;
        int aboveAverage = 0;

        // Enter 10 numbers
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
            sum += numbers[i];
        }

        max = numbers[0];
        min = numbers[0];

        // Find maximum and minimum
        for (int i = 0; i < 10; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }

            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        average = (double) sum / 10;

        // Count values above average
        for (int i = 0; i < 10; i++) {
            if (numbers[i] > average) {
                aboveAverage++;
            }
        }

        System.out.println("\nSum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
        System.out.println("Values above average = " + aboveAverage);

        input.close();
    }
}
