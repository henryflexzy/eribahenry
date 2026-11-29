
import java.util.Scanner;

public class task87 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] matrix = new int[3][3];

        // Enter matrix elements
        System.out.println("Enter 9 matrix elements:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                System.out.print("Enter element [" +
                        i + "][" + j + "]: ");

                matrix[i][j] = input.nextInt();
            }
        }

        // Print matrix
        System.out.println("\nMatrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }

        // Sum of each row
        System.out.println("\nSum of Each Row:");

        for (int i = 0; i < 3; i++) {

            int rowSum = 0;

            for (int j = 0; j < 3; j++) {
                rowSum += matrix[i][j];
            }

            System.out.println("Row " + (i + 1) +
                    " = " + rowSum);
        }

        // Sum of each column
        System.out.println("\nSum of Each Column:");

        for (int j = 0; j < 3; j++) {

            int columnSum = 0;

            for (int i = 0; i < 3; i++) {
                columnSum += matrix[i][j];
            }

            System.out.println("Column " + (j + 1) +
                    " = " + columnSum);
        }

        // Main diagonal sum
        int diagonalSum = 0;

        for (int i = 0; i < 3; i++) {
            diagonalSum += matrix[i][i];
        }

        System.out.println("\nMain Diagonal Sum = " +
                diagonalSum);

        input.close();
    }
}
