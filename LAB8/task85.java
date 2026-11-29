
import java.util.Arrays;
import java.util.Scanner;

public class task85 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = {40, 10, 50, 20, 30};

        // Sort the array
        Arrays.sort(numbers);

        System.out.println("Sorted Array: " +
                Arrays.toString(numbers));

        System.out.print("Enter number to search: ");
        int target = input.nextInt();

        int low = 0;
        int high = numbers.length - 1;
        int comparisons = 0;
        int position = -1;

        // Binary Search
        while (low <= high) {

            int mid = (low + high) / 2;
            comparisons++;

            if (numbers[mid] == target) {
                position = mid;
                break;
            }

            if (numbers[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (position != -1) {
            System.out.println("Number found at index: " + position);
        } else {
            System.out.println("Number not found.");
        }

        System.out.println("Number of comparisons: " + comparisons);

        input.close();
    }
}
