package LAB3;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task37A {

    public static void main(String[] args) {

        try {

            File file = new File("scores.txt");

            Scanner input = new Scanner(file);

            int sum = 0;
            int largest = Integer.MIN_VALUE;
            int count = 0;

            while (input.hasNextInt()) {

                int number = input.nextInt();

                sum += number;

                if (number > largest) {
                    largest = number;
                }

                count++;
            }

            input.close();

            if (count == 0) {
                System.out.println("No valid scores were found.");
                return;
            }

            double average = (double) sum / count;

            System.out.println("Sum: " + sum);
            System.out.println("Largest: " + largest);
            System.out.printf("Average: %.2f%n", average);

        } catch (FileNotFoundException e) {

            System.out.println(
                    "Sorry! The scores.txt file does not exist."
            );

            System.out.println(
                    "Please create the file and try again."
            );
        }
    }
}