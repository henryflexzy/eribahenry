
import java.util.Arrays;

public class task84 {

    // Bubble Sort
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void main(String[] args) {

        int[][] tests = {
            {1, 2, 3, 4, 5},       // Sorted
            {5, 4, 3, 2, 1},       // Reversed
            {8, 3, 6, 1, 9}        // Random
        };

        for (int i = 0; i < tests.length; i++) {

            int[] bubble = tests[i].clone();
            int[] selection = tests[i].clone();
            int[] builtIn = tests[i].clone();

            bubbleSort(bubble);
            selectionSort(selection);
            Arrays.sort(builtIn);

            System.out.println("\nTest " + (i + 1));

            System.out.println("Bubble Sort: " +
                    Arrays.toString(bubble));

            System.out.println("Selection Sort: " +
                    Arrays.toString(selection));

            System.out.println("Arrays.sort(): " +
                    Arrays.toString(builtIn));
        }
    }
}
