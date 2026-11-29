
import java.util.Random;

public class task86 {

    public static void main(String[] args) {

        Random random = new Random();

        int[] frequency = new int[7];

        // Generate 60 random dice throws
        for (int i = 0; i < 60; i++) {

            int dice = random.nextInt(6) + 1;

            frequency[dice]++;
        }

        // Print frequency of each dice face
        System.out.println("Dice Frequency:");

        for (int i = 1; i <= 6; i++) {

            System.out.println("Face " + i +
                    " occurred " + frequency[i] + " times.");
        }
    }
}
