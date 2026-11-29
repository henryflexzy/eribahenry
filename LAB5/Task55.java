package LAB5;
public class Task55 {

    public static void main(String[] args) {

        int rows = 5;

        // 1. Right triangle of stars
        System.out.println("RIGHT TRIANGLE");

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print("* ");
            }

            System.out.println();
        }


        // 2. Inverted triangle of stars
        System.out.println("\nINVERTED TRIANGLE");

        for (int i = rows; i >= 1; i--) {

            for (int j = 1; j <= i; j++) {

                System.out.print("* ");
            }

            System.out.println();
        }


        // 3. Number pyramid
        System.out.println("\nNUMBER PYRAMID");

        for (int i = 1; i <= rows; i++) {

            // Print spaces
            for (int j = 1; j <= rows - i; j++) {

                System.out.print(" ");
            }

            // Print ascending numbers
            for (int j = 1; j <= i; j++) {

                System.out.print(j);
            }

            // Print descending numbers
            for (int j = i - 1; j >= 1; j--) {

                System.out.print(j);
            }

            System.out.println();
        }
    }
}