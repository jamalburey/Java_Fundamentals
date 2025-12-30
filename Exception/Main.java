package java_essentials.Exception;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /* Exception = An event that interrupts the normal flow of a program
                       Examples: dividing by zero, file not found, input mismatch
                       Surround any risky code with try{} blocks. */

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Please enter a number: ");
            int number = sc.nextInt();
            System.out.println("You entered: " + number);

        } catch (Exception e) { // Catch all exceptions (not ideal in production)
            System.out.println("Something went wrong. Please check your input!");
        } finally {
            System.out.println("Cleanup actions (e.g., closing resources) can go here.");
        }

        sc.close();
    }
}
