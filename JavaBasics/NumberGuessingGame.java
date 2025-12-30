package java_essentials.JavaBasics;

import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        // Generate a random number between 1 and 10
        int randomNumber = r.nextInt(10) + 1;
        int guess;
        int attempts = 0;

        System.out.println("=== Number Guessing GAME ===");
        System.out.println("Guess a number between 1 and 10:");

        do {
            System.out.print("Please enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < randomNumber) {
                System.out.println("Number too low. Try again.");
            } else if (guess > randomNumber) {
                System.out.println("Number too high. Try again.");
            }

        } while (guess != randomNumber);

        System.out.println("Congratulations! You have won the game in " + attempts + " attempt(s).");
        sc.close();
    }
}
