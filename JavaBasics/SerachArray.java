package java_essentials.JavaBasics;

import java.util.Scanner;

/**
 * SerachArray.java
 *
 * Searches for a specific element in an array of fruits and prints its index if found.
 */
public class SerachArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] fruits = {"Apple", "Orange", "Banana"};
        String target;
        boolean isFound = false;

        System.out.print("Please enter a fruit to search for: ");
        target = sc.nextLine();

        for (int i = 0; i < fruits.length; i++) {
            if (fruits[i].equalsIgnoreCase(target)) {  // Use equalsIgnoreCase for case-insensitive search
                System.out.println("Element found at index " + i);
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            System.out.println("Element not found in the array.");
        }

        sc.close();
    }
}
