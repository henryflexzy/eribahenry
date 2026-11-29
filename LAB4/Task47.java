package LAB4;
import java.util.Scanner;

public class Task47 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = input.nextInt();

        System.out.print("Enter month number (1-12): ");
        int month = input.nextInt();

        int days;

        if (year <= 0 || month < 1 || month > 12) {

            System.out.println("Invalid year or month.");

        } else {

            switch (month) {

                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:

                    days = 31;
                    System.out.println("Number of days: " + days);
                    break;

                case 4:
                case 6:
                case 9:
                case 11:

                    days = 30;
                    System.out.println("Number of days: " + days);
                    break;

                case 2:

                    // Check for leap year
                    if ((year % 400 == 0) ||
                        (year % 4 == 0 && year % 100 != 0)) {

                        days = 29;

                    } else {

                        days = 28;
                    }

                    System.out.println("Number of days: " + days);
                    break;
            }
        }

        input.close();
    }
}