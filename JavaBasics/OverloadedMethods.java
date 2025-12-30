package java_essentials.JavaBasics;

/**
 * OverloadedMethods.java
 *
 * Demonstrates method overloading in Java.
 * Multiple methods with the same name but different parameters.
 */

public class OverloadedMethods {

    public static void main(String[] args) {

        // Demonstrating overloaded add methods
        System.out.println(add(1, 2));              // 2 parameters
        System.out.println(add(1, 2, 3));           // 3 parameters
        System.out.println(add(1, 2, 4, 3));        // 4 parameters

        // Demonstrating another method with different parameters
        System.out.println(bakePizza("Stuffed crust", "American"));
    }

    // Overloaded methods for addition
    static double add(double a, double b) {
        return a + b;
    }

    static double add(double a, double b, double c) {
        return a + b + c;
    }

    static double add(double a, double b, double c, int d) {
        return a + b + c + d;
    }

    // Method demonstrating custom message
    static String bakePizza(String bread, String cheese) {
        return bread + " Pizza, with " + cheese + " cheese... ENJOY!";
    }
}
