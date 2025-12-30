package java_essentials.HangMan;

import java.util.ArrayList;
import java.util.Scanner;

/* Simple Java Hangman Game */
public class Main {
    public static void main(String[] args) {

        String word = "egotalkin"; // Word to guess
        Scanner sc = new Scanner(System.in);

        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        // Initialize wordState with underscores
        for (int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }

        System.out.println("***********************");
        System.out.println("Welcome to JAVA HANGMAN");
        System.out.println("***********************\n");

        while (wrongGuesses <= 6) {

            System.out.print("Word: ");
            for (char c : wordState) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.println("Guess a letter!");
            char guess = sc.next().toLowerCase().charAt(0);

            if (word.indexOf(guess) >= 0) {
                System.out.println("Correct guess!\n");

                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        wordState.set(i, guess);
                    }
                }

                if (!wordState.contains('_')) {
                    System.out.println(getHangMan(wrongGuesses));
                    System.out.println("YOU WIN!");
                    System.out.println("The word was: " + word);
                    break;
                }
            } else {
                System.out.println("Wrong guess!");
                System.out.println(getHangMan(wrongGuesses));
                wrongGuesses++;
            }
        }

        System.out.println("GAME OVER! THANKS FOR PLAYING");
        sc.close();
    }

    /* Returns a visual representation of Hangman based on wrong guesses */
    static String getHangMan(int wrongGuesses) {
        return switch (wrongGuesses) {
            case 0 -> "\n\n\n";
            case 1 -> " o\n\n\n";
            case 2 -> " o\n |\n\n";
            case 3 -> " o\n |\\\n\n";
            case 4 -> " o\n/|\\\n\n";
            case 5 -> " o\n/|\\\n  \\\n\n";
            case 6 -> " x\n/|\\\n/ \\\n\n";
            default -> "";
        };
    }
}
