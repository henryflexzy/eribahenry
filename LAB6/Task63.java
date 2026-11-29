class Rectangle {
    private double length;
    private double width;

    public void setLength(double length) {
        if (length < 0) {
            System.out.println("Invalid length! Negative values are not allowed.");
        } else {
            this.length = length;
        }
    }

    public void setWidth(double width) {
        if (width < 0) {
            System.out.println("Invalid width! Negative values are not allowed.");
        } else {
            this.width = width;
        }
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

public class Task63 {
    public static void main(String[] args) {

        Rectangle r = new Rectangle();

        r.setLength(10);
        r.setWidth(5);

        System.out.println("Length: " + r.getLength());
        System.out.println("Width: " + r.getWidth());

        // Testing invalid values
        r.setLength(-20);
        r.setWidth(-5);

        System.out.println("Length: " + r.getLength());
        System.out.println("Width: " + r.getWidth());
    }
}