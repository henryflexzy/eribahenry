package LAB7;
public class Task73 {

    // Area of a square
    static double area(int side) {
        return side * side;
    }

    // Area of a rectangle
    static double area(int length, int width) {
        return length * width;
    }

    // Area of a circle
    static double area(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {

        System.out.println("Area of Square: " + area(5));

        System.out.println("Area of Rectangle: " + area(5, 10));

        System.out.printf("Area of Circle: %.2f%n", area(7.0));
    }
}