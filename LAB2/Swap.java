package LAB2;
public class Swap {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        int temp;

        // Swap the values
        temp = a;
        a = b;
        b = temp;

        // Print the swapped values
        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
    }
}