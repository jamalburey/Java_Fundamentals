package java_essentials.JavaBasics;

import java.util.Scanner;

/**
 * WhileLoops.java
 *
 * Demonstrates while loops and do-while loops in Java
 * with common user input validation examples.
 */
public class WhileLoops {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Example 1: Require non-empty name
        String name = "";
        while (name.isEmpty()) {
            System.out.print("Please enter your name: ");
            name = sc.nextLine();
        }
        System.out.println("Hello " + name + "!\n");

        // Example 2: Loop until user quits
        String response = "";
        while (!response.equals("q")) {
            System.out.println("You are playing a game.");
            System.out.print("Press Q to quit: ");
            response = sc.nextLine().toLowerCase();
        }
        System.out.println("You have quit the game.\n");

        // Example 3: Age validation (do-while)
        int age;
        do {
            System.out.print("Please enter your age: ");
            age = sc.nextInt();
        } while (age < 0);

        System.out.println("You are " + age + " years old.\n");

        // Example 4: Number range validation
        int number = 0;
        while (number < 1 || number > 10) {
            System.out.print("Please enter a number between 1 and 10: ");
            number = sc.nextInt();
        }

        System.out.println("You picked " + number);
        System.out.println("\nThanks for playing, " + name + "!");

        sc.close();
    }
}
