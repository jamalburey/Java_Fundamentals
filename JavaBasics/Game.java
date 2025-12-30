package java_essentials.JavaBasics;

import java.util.Scanner;

public class Game {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // MAD LIBS GAME
        System.out.println("Welcome to the Mad Libs Game!");

        System.out.print("Enter an adjective (description): ");
        String adjective1 = sc.nextLine();

        System.out.print("Enter a noun (animal or person): ");
        String noun1 = sc.nextLine();

        System.out.print("Enter another adjective (description): ");
        String adjective2 = sc.nextLine();

        System.out.print("Enter a verb ending with -ing (action): ");
        String verb1 = sc.nextLine();

        System.out.print("Enter a final adjective (description): ");
        String adjective3 = sc.nextLine();

        System.out.println("\n--- Your Mad Libs Story ---");
        System.out.println("Today I went to a " + adjective1 + " zoo.");
        System.out.println("In an exhibit, I saw a " + adjective2 + " " + noun1 + ".");
        System.out.println(noun1 + " was " + adjective2 + " and " + verb1 + "!");
        System.out.println("I was " + adjective3 + ".");

        sc.close();
    }
}
