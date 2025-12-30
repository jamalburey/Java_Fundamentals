package java_essentials.JavaBasics;

import java.util.Scanner;

/**
 * ShoppingCart.java
 *
 * Simple shopping cart program that calculates the total price
 * for a given item, price, and quantity.
 */
public class ShoppingCart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.print("What item would you like to buy? ");
        item = sc.nextLine();

        System.out.print("How much are you willing to pay for a " + item + "? ");
        price = sc.nextDouble();

        System.out.print("How many " + item + "(s) would you like? ");
        quantity = sc.nextInt();

        total = price * quantity;

        System.out.println("\nYou have bought " + quantity + " " + item + "(s).");
        System.out.printf("Your total is: %c%.2f\n", currency, total);

        sc.close();
    }
}
