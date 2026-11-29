package LAB7;
class MathUtil {

    // Check if a number is prime
    static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    // Calculate factorial
    static long factorial(int n) {

        long result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    // Find GCD of two numbers
    static int gcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return Math.abs(a);
    }

    // Calculate power
    static long power(int base, int exponent) {

        long result = 1;

        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }

        return result;
    }
}

public class Task75 {

    public static void main(String[] args) {

        // Testing isPrime
        System.out.println("PRIME NUMBERS");
        System.out.println(MathUtil.isPrime(2));
        System.out.println(MathUtil.isPrime(5));
        System.out.println(MathUtil.isPrime(9));
        System.out.println(MathUtil.isPrime(11));

        // Testing factorial
        System.out.println("\nFACTORIAL");
        System.out.println(MathUtil.factorial(3));
        System.out.println(MathUtil.factorial(4));
        System.out.println(MathUtil.factorial(5));
        System.out.println(MathUtil.factorial(6));

        // Testing GCD
        System.out.println("\nGCD");
        System.out.println(MathUtil.gcd(12, 8));
        System.out.println(MathUtil.gcd(20, 10));
        System.out.println(MathUtil.gcd(15, 5));
        System.out.println(MathUtil.gcd(18, 12));

        // Testing power
        System.out.println("\nPOWER");
        System.out.println(MathUtil.power(2, 2));
        System.out.println(MathUtil.power(2, 3));
        System.out.println(MathUtil.power(3, 2));
        System.out.println(MathUtil.power(5, 2));
    }
}