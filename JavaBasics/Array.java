package java_essentials.JavaBasics;

import java.util.Arrays;

public class Array {

    public static void main(String[] args) {

        // Array = a collection of values of the same data type
        // Think of it as a variable that can store more than one value

        String fruit = "Apple";

        String[] fruits = {"Apple", "Orange", "Banana"};

        Arrays.sort(fruits);
        Arrays.fill(fruits, "Pineapples");

        int length = fruits.length;

        // Print all elements using a standard for loop
        for (int i = 0; i < length; i++) {
            System.out.println(fruits[i]);
        }

        System.out.println(fruit);
        System.out.println(length);
        System.out.println(fruits[1]);
        System.out.println(fruits.length);

        // Enhanced for loop
        for (String eachFruit : fruits) {
            System.out.println(eachFruit);
        }
    }
}
