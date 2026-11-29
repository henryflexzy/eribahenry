package LAB3;
import java.util.Scanner;

public class Task32 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first score: ");
        double score1 = input.nextDouble();

        System.out.print("Enter second score: ");
        double score2 = input.nextDouble();

        System.out.print("Enter third score: ");
        double score3 = input.nextDouble();

        double average = (score1 + score2 + score3) / 3;

        System.out.printf("Average score: %.1f%n", average);

        input.close();
    }
}