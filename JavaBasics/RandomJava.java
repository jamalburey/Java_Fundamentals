package java_essentials.JavaBasics;

import java.util.Random;

/**
 * RandomJava.java
 *
 * Demonstrates the use of the Random class in Java.
 * Generates random integers, doubles, and boolean values.
 */

public class RandomJava {

    public static void main(String[] args) {

        Random rand = new Random();

        // Random integers
        int number1 = rand.nextInt(1, 6); // 1 to 5
        int number2 = rand.nextInt(1, 6);
        int number3 = rand.nextInt(1, 6);

        System.out.println("Random integers:");
        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);

        // Random double
        double number4 = rand.nextDouble(0.01, 1.5); // 0.01 to 1.5
        System.out.println("Random double:");
        System.out.println(number4);

        // Random boolean
        boolean isHeads = rand.nextBoolean();
        System.out.println("Coin flip result:");
        if (isHeads) {
            System.out.println("HEADS!");
        } else {
            System.out.println("TAILS");
        }
    }
}
