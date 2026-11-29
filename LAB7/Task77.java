package LAB7;
public class Task77 {

    // Check whether a number is palindrome
    static boolean isPalindrome(int n) {

        int original = n;
        int reversed = 0;

        while (n > 0) {

            int digit = n % 10;

            reversed = reversed * 10 + digit;

            n = n / 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {

        System.out.println("Palindrome numbers from 100 to 999:");

        for (int i = 100; i <= 999; i++) {

            if (isPalindrome(i)) {
                System.out.print(i + " ");
            }
        }
    }
}