package java_essentials.JavaBasics;

import java.util.Scanner;

public class LogicOperators {

    public static void main(String[] args) {

        // Demonstrates logical operators: && (AND), || (OR), ! (NOT)

        double temp = 35;
        boolean isSunny = false;

        if (temp <= 30 && temp >= 0 && isSunny) {
            System.out.println("The weather is good :)");
            System.out.println("It is sunny outside");
        } else if (temp <= 30 && temp >= 0 && !isSunny) {
            System.out.println("The weather is good");
            System.out.println("It is cloudy outside");
        } else if (temp > 30 || temp < 0) {
            System.out.println("The weather is bad");
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter your new username: ");
        String username = sc.nextLine();

        // Username rules:
        // 1. Must be 4-12 characters
        // 2. Cannot contain spaces or underscores
        if (username.length() < 4 || username.length() > 12) {
            System.out.println("Username must be between 4-12 characters.");
        } else if (username.contains(" ") || username.contains("_")) {
            System.out.println("Username cannot contain spaces or underscores.");
        } else {
            System.out.println("Welcome, " + username + "!");
        }

        sc.close();
    }
}
