
import java.util.Scanner;

public class task96 {

    public static boolean isValidEmail(String email) {

        // Check for spaces
        if (email.contains(" ")) {
            return false;
        }

        // Check exactly one @
        int atPosition = email.indexOf('@');

        if (atPosition == -1 ||
            atPosition != email.lastIndexOf('@')) {
            return false;
        }

        // Check for a dot after @
        int dotPosition = email.indexOf('.', atPosition + 1);

        if (dotPosition == -1) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your email: ");
        String email = input.nextLine();

        if (isValidEmail(email)) {
            System.out.println("Valid email.");
        } else {
            System.out.println("Invalid email.");
        }

        input.close();
    }
}
