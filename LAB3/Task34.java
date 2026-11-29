package LAB3;
import java.util.Scanner;

public class Task34 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first item: ");
        String item1 = input.nextLine();

        System.out.print("Enter price: ");
        double price1 = input.nextDouble();

        input.nextLine();

        System.out.print("Enter second item: ");
        String item2 = input.nextLine();

        System.out.print("Enter price: ");
        double price2 = input.nextDouble();

        input.nextLine();

        System.out.print("Enter third item: ");
        String item3 = input.nextLine();

        System.out.print("Enter price: ");
        double price3 = input.nextDouble();

        double total = price1 + price2 + price3;

        System.out.println("\n========== CUSTOMER BILL ==========");

        System.out.printf("%-20s %10s%n", "ITEM", "PRICE");

        System.out.println("-----------------------------------");

        System.out.printf("%-20s %10.2f%n", item1, price1);
        System.out.printf("%-20s %10.2f%n", item2, price2);
        System.out.printf("%-20s %10.2f%n", item3, price3);

        System.out.println("-----------------------------------");

        System.out.printf("%-20s %10.2f%n", "TOTAL", total);

        input.close();
    }
}