package java_essentials.JavaBasics;

import java.util.Scanner;
import java.util.Random;

/**
 * RPS.java
 *
 * A simple Rock-Paper-Scissors game between the user and the computer.
 * The user inputs a move, the computer randomly chooses, and the result is displayed.
 */

public class RPS {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        String playAgain = "yes";

        System.out.println();
        System.out.println("*********************");
        System.out.println("   ROCK, PAPER, SCISSORS   ");
        System.out.println("*********************");

        String[] choices = {"rock", "paper", "scissors"};

        while (playAgain.equalsIgnoreCase("yes")) {

            System.out.print("Enter your move (rock, paper, scissors): ");
            String playerChoice = sc.nextLine().toLowerCase();

            if (!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")) {
                System.out.println("Invalid Choice. Please try again.");
                continue; // skip the rest of the loop and ask again
            }

            String computerChoice = choices[r.nextInt(3)];
            System.out.println("Computer Choice: " + computerChoice);

            if (playerChoice.equals(computerChoice)) {
                System.out.println("TIE!");
            } else if (playerChoice.equals("rock") && computerChoice.equals("scissors") ||
                       playerChoice.equals("paper") && computerChoice.equals("rock") ||
                       playerChoice.equals("scissors") && computerChoice.equals("paper")) {
                System.out.println("YOU WIN!");
            } else {
                System.out.println("YOU LOSE!");
            }

            System.out.print("Play again? (Yes/No): ");
            playAgain = sc.nextLine().toLowerCase();
        }

        System.out.println("THANKS FOR PLAYING!");
        sc.close();
    }
}
