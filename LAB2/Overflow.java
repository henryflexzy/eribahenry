package LAB2;

public class Overflow {
    public static void main(String[] args) {

        // Integer overflow
        int number = Integer.MAX_VALUE;

        System.out.println("Maximum Integer Value: " + number);
        System.out.println("Integer MAX_VALUE + 1: " + (number + 1));

        // Using long
        long bigNumber = (long) Integer.MAX_VALUE + 1;

        System.out.println("Using long: " + bigNumber);
    }
}
