import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = new Random().nextInt(20) + 1; // 1 to 20
        int guess = 0;
        int tries = 0;

        System.out.println("I am thinking of a number from 1 to 20.");
        while (guess != secret) {
            System.out.print("Your guess: ");
            guess = input.nextInt();
            tries++;

            if (guess < secret) {
                System.out.println("Too low");
            } else if (guess > secret) {
                System.out.println("Too high");
            }
        }
        System.out.println("Correct! Tries: " + tries);
    }
}
