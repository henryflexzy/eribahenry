package LAB3;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Task36 {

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

            System.out.println("\nFive names saved successfully to names.txt");

        } catch (IOException e) {

            System.out.println("Error: Unable to create or write to the file.");
        }

        input.close();
    }
}