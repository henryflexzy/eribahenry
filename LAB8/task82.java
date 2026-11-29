
import java.util.Scanner;

public class task82 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];
        int[] reversed = new int[5];

        // Enter array elements
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number: ");
            numbers[i] = input.nextInt();
        }

        // Print original array
        System.out.print("\nOriginal Array: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Print in reverse order
        System.out.print("\nReversed Order: ");
        for (int i = 4; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        // Create reversed copy
        for (int i = 0; i < 5; i++) {
            reversed[i] = numbers[4 - i];
        }

        // Print reversed copy
        System.out.print("\nReversed Copy: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(reversed[i] + " ");
        }

        // Original remains unchanged
        System.out.print("\nOriginal Array Again: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(numbers[i] + " ");
        }

        input.close();
    }
}
