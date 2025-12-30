package java_essentials.ArrayLists;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 * Demonstrates basic operations with ArrayLists:
 * add, remove, set, get, sort, and user input.
 */
public class ArrayListDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create a resizable array of fruits
        ArrayList<String> fruits = new ArrayList<>();

        // Add elements
        fruits.add("Apples");
        fruits.add("Oranges");
        fruits.add("Bananas");
        fruits.add("Bananas");
        fruits.add("Celery");
        fruits.add("Apples");
        fruits.add("Bananas");

        // Remove element at index 4 (Celery)
        fruits.remove(4);

        // Replace first element with Pineapple
        fruits.set(0, "Pineapple");

        // Access element at index 0
        System.out.println("First fruit: " + fruits.get(0));

        // Display the size of the list
        System.out.println("\nSize of fruits list: " + fruits.size());

        // Display unsorted list
        System.out.println("\nUnsorted fruits list: " + fruits);

        // Sort the list
        Collections.sort(fruits);
        System.out.println("\nSorted fruits list: " + fruits);

        // Display each fruit individually
        System.out.println("\nFruits:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // ==== EXERCISE 1: User input ====
        ArrayList<String> foodList = new ArrayList<>();
        System.out.print("\nHow many foods would you like to add? ");
        int numOfFood = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 1; i <= numOfFood; i++) {
            System.out.print("Enter food #" + i + ": ");
            String foodItem = sc.nextLine();
            foodList.add(foodItem);
        }

        System.out.println("\nYour food list: " + foodList);

        sc.close();
    }
}
