package java_essentials.JavaBasics;

/**
 * PrintfStatement.java
 *
 * Demonstrates the use of printf statements in Java.
 * Shows placeholders for different data types, formatting numbers, and padding integers.
 */

public class PrintfStatement {

    public static void main(String[] args) {

        String name = "Spongebob";
        char firstLetter = 'S';
        int age = 30;
        double height = 60.5;
        boolean isEmployed = true;

        System.out.println("=== Basic Placeholders ===");
        // String
        System.out.printf("Hello %s\n", name);
        // Character
        System.out.printf("Your name starts with a %c\n", firstLetter);
        // Integer
        System.out.printf("You are %d years old\n", age);
        // Double
        System.out.printf("You are %.1f inches tall\n", height);
        // Boolean
        System.out.printf("Employed: %b\n", isEmployed);
        // Mix and Match
        System.out.printf("%s is %d years old\n", name, age);

        System.out.println("\n=== Number Formatting ===");
        double price1 = 9.99;
        double price2 = 10000000.15;
        double price3 = -54.01;

        System.out.printf("%+.2f\n", price1);         // Always shows + or - sign
        System.out.printf("%,+.2f\n", price2);        // Adds commas for thousands
        System.out.printf("%(.2f\n", price3);         // Wraps negative numbers in parentheses
        System.out.printf("%.1f is price 1, %.2f is price 2, %.3f is price 3\n", price1, price2, price3);

        System.out.println("\n=== Integer Padding ===");
        int id1 = 1;
        int id2 = 23;
        int id3 = 456;
        int id4 = 7890;

        // Pads numbers with leading zeros to make 4 digits
        System.out.printf("%04d\n", id1);
        System.out.printf("%04d\n", id2);
        System.out.printf("%04d\n", id3);
        System.out.printf("%04d\n", id4);
    }
}
