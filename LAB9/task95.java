
import java.util.Scanner;

public class task95 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        // Split sentence into words
        String[] words = sentence.trim().split("\\s+");

        // Handle empty sentence
        if (sentence.trim().isEmpty()) {
            System.out.println("Number of words: 0");
            System.out.println("Longest word: None");
            input.close();
            return;
        }

        String longest = words[0];

        // Find longest word
        for (int i = 0; i < words.length; i++) {

            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        // Print number of words
        System.out.println("Number of words: " + words.length);

        // Print longest word
        System.out.println("Longest word: " + longest);

        // Print each word on its own line
        System.out.println("Each word:");

        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i]);
        }

        input.close();
    }
}
