package LAB3;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Task37B {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            PrintWriter output = new PrintWriter(
                    new FileWriter("names.txt")
            );

            for (int i = 1; i <= 5; i++) {

                System.out.print("Enter name " + i + ": ");

                String name = input.nextLine();

                output.println(i + ". " + name);
            }

            output.close();

            System.out.println("Names saved successfully!");

        } catch (IOException e) {

            System.out.println(
                    "Sorry! The file could not be created or written."
            );
        }

        input.close();
    }
}