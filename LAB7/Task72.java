package LAB7;
public class Task72 {

    // Convert Celsius to Fahrenheit
    static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    // Convert Fahrenheit to Celsius
    static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static void main(String[] args) {

        System.out.println("Celsius\tFahrenheit\tConverted Back");

        for (int c = 0; c <= 100; c += 10) {

            double f = celsiusToFahrenheit(c);

            double result = fahrenheitToCelsius(f);

            System.out.printf("%d\t%.2f\t\t%.2f%n",
                    c, f, result);
        }
    }
}