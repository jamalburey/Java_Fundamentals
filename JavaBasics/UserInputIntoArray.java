package java_essentials.JavaBasics;

import java.util.Scanner;

/**
 * UserInputIntoArray.java
 *
 * Demonstrates how to take user input and store it in an array.
 */
public class UserInputIntoArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("How many foods do you want to add? ");
        int size = sc.nextInt();
        sc.nextLine(); // consume newline

        String[] foods = new String[size];

        for (int i = 0; i < foods.length; i++) {
            System.out.print("Enter food #" + (i + 1) + ": ");
            foods[i] = sc.nextLine();
        }

        System.out.println("\nYou entered:");
        for (String food : foods) {
            System.out.println("- " + food);
        }

        System.out.println("\nTotal items: " + foods.length);

        sc.close();
    }
}
