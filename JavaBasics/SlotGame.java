package java_essentials.JavaBasics;

import java.util.Scanner;
import java.util.Random;

public class SlotGame {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        int balance = 100;
        int bet;
        int payout;
        String[] row;
        String playAgain;

        // DISPLAY WELCOME MESSAGE
        System.out.println("\n***********************");
        System.out.println("    Welcome to Java Slots   ");
        System.out.println("Symbols: $  &  %  #  @");
        System.out.println("***********************\n");

        while (balance > 0) {
            System.out.println("Current Balance: $" + balance);
            System.out.print("Place your bet amount: ");
            bet = sc.nextInt();
            sc.nextLine(); // Consume leftover newline

            if (bet > balance) {
                System.out.println("INSUFFICIENT FUNDS\n");
                continue;
            } else if (bet <= 0) {
                System.out.println("Bet must be greater than 0\n");
                continue;
            } else {
                balance -= bet;
            }

            System.out.println("\nSpinning.....\n");
            row = spinRow();
            printRow(row);
            payout = getPayout(row, bet);

            if (payout > 0) {
                System.out.println("You won $" + payout + "!\n");
                balance += payout;
            } else {
                System.out.println("Sorry, you lost this round :(\n");
            }

            System.out.print("Do you want to play again? (Y/N): ");
            playAgain = sc.nextLine().toUpperCase();

            if (!playAgain.equals("Y")) {
                break;
            }
        }

        System.out.println("\nGAME OVER! Your final balance is $" + balance);
        System.out.println("Thanks for playing!");

        sc.close();
    }

    // Generates a random row of 3 symbols
    static String[] spinRow() {
        String[] symbols = {" $ ", " & ", " % ", " # ", " @ "};
        String[] row = new String[3];
        Random random = new Random();

        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];
        }

        return row;
    }

    // Prints the row in a visually appealing format
    static void printRow(String[] row) {
        System.out.println("*****************");
        System.out.println(" " + String.join(" | ", row));
        System.out.println("*****************\n");
    }

    // Calculates payout based on the matching symbols
    static int getPayout(String[] row, int bet) {

        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case " $ " -> bet * 3;
                case " & " -> bet * 4;
                case " % " -> bet * 5;
                case " # " -> bet * 10;
                case " @ " -> bet * 20;
                default -> 0;
            };
        } else if (row[0].equals(row[1]) || row[1].equals(row[2]) || row[0].equals(row[2])) {
            String matchSymbol = row[0].equals(row[1]) ? row[0] :
                                 row[1].equals(row[2]) ? row[1] : row[2];
            return switch (matchSymbol) {
                case " $ " -> bet * 2;
                case " & " -> bet * 3;
                case " % " -> bet * 4;
                case " # " -> bet * 5;
                case " @ " -> bet * 10;
                default -> 0;
            };
        }

        return 0;
    }
}
