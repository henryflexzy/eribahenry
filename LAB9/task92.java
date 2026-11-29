
import java.util.Scanner;

public class task92 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String word1 = input.next();

        System.out.print("Enter second word: ");
        String word2 = input.next();

        // Check exact equality
        if (word1.equals(word2)) {
            System.out.println("The words are equal.");
        } else {
            System.out.println("The words are not equal.");
        }

        // Check equality ignoring case
        if (word1.equalsIgnoreCase(word2)) {
            System.out.println("They are equal ignoring case.");
        } else {
            System.out.println("They are not equal ignoring case.");
        }

        // Alphabetical comparison
        int result = word1.compareToIgnoreCase(word2);

        if (result < 0) {
            System.out.println(word1 + " comes first alphabetically.");
        } else if (result > 0) {
            System.out.println(word2 + " comes first alphabetically.");
        } else {
            System.out.println("Both words are alphabetically equal.");
        }

        input.close();
    }
}
