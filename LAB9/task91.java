
import java.util.Scanner;

public class task91 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        System.out.println("Length: " + sentence.length());

        if (sentence.length() > 0) {
            System.out.println("First Character: " +
                    sentence.charAt(0));

            System.out.println("Last Character: " +
                    sentence.charAt(sentence.length() - 1));
        }

        System.out.println("Uppercase: " +
                sentence.toUpperCase());

        System.out.println("Lowercase: " +
                sentence.toLowerCase());

        input.close();
    }
}
