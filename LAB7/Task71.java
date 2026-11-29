package LAB7;
public class Task71 {

    // Method to calculate the cube of a number
    static int cube(int n) {
        return n * n * n;
    }

    // Method to check if a number is odd
    static boolean isOdd(int n) {
        return n % 2 != 0;
    }

    // Method to find the largest of three numbers
    static int maxOfThree(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {

        System.out.println("Cube: " + cube(3));

        System.out.println("Is Odd: " + isOdd(7));

        System.out.println("Maximum: " + maxOfThree(10, 25, 15));
    }
}