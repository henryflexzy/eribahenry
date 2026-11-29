package LAB3;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task35 {

    public static void main(String[] args) {

        int sum = 0;
        int largest = Integer.MIN_VALUE;
        int count = 0;

        try {

            File file = new File("scores.txt");
            Scanner input = new Scanner(file);

            while (input.hasNextInt()) {

                int score = input.nextInt();

                sum += score;

                if (score > largest) {
                    largest = score;
                }

                count++;
            }

            input.close();

            if (count == 0) {
                System.out.println("The file contains no scores.");
                return;
            }

            double average = (double) sum / count;

            System.out.println("Sum: " + sum);
            System.out.println("Largest value: " + largest);
            System.out.printf("Average: %.2f%n", average);

        } catch (FileNotFoundException e) {

            System.out.println("Sorry, scores.txt was not found.");
        }
    }
}