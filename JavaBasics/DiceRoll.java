package java_essentials.JavaBasics;

import java.util.Scanner;
import java.util.Random;

public class DiceRoll {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Please enter the number of dice to roll: ");
        int numOfDice = sc.nextInt();
        int total = 0;

        if (numOfDice > 0) {
            for (int i = 0; i < numOfDice; i++) {
                int roll = random.nextInt(1, 7); // 1 to 6
                printDie(roll);
                System.out.println("You rolled " + roll);
                total += roll;
            }
            System.out.println("The total of all dice is " + total);
        } else {
            System.out.println("You cannot roll negative dice. Number must be greater than 0.");
        }

        sc.close();
    }

    static void printDie(int roll) {
        String dice1 = """
             -------
            |       |
            |   *   |
            |       |
             -------
        """;

        String dice2 = """
             -------
            | *     |
            |       |
            |     * |
             -------
        """;

        String dice3 = """
             -------
            | *     |
            |   *   |
            |     * |
             -------
        """;

        String dice4 = """
             -------
            | *   * |
            |       |
            | *   * |
             -------
        """;

        String dice5 = """
             -------
            | *   * |
            |   *   |
            | *   * |
             -------
        """;

        String dice6 = """
             -------
            | *   * |
            | *   * |
            | *   * |
             -------
        """;

        switch (roll) {
            case 1 -> System.out.print(dice1);
            case 2 -> System.out.print(dice2);
            case 3 -> System.out.print(dice3);
            case 4 -> System.out.print(dice4);
            case 5 -> System.out.print(dice5);
            case 6 -> System.out.print(dice6);
        }
    }
}
