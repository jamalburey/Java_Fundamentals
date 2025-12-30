package java_essentials.JavaBasics;

public class MathMethods {

    public static void main(String[] args) {

        // ===========================
        // MATH CONSTANTS
        // ===========================
        System.out.println("PI: " + Math.PI);       // Ratio of a circle's circumference to its diameter
        System.out.println("TAU: " + Math.TAU);     // 2 * PI (Java 21+)
        System.out.println("Euler's Number (E): " + Math.E);

        // ===========================
        // MATH METHODS
        // ===========================
        double result1 = Math.pow(2, 5);      // Exponentiation: 2^5
        double result2 = Math.abs(-5);        // Absolute value
        double result3 = Math.sqrt(9);        // Square root
        double result4 = Math.round(3.14);    // Rounding
        double result5 = Math.ceil(3.14);     // Round up
        double result6 = Math.floor(3.99);    // Round down
        double result7 = Math.max(10, 20);    // Maximum
        double result8 = Math.min(10, 20);    // Minimum

        // ===========================
        // PRINT RESULTS
        // ===========================
        System.out.println("\nPow(2,5): " + result1);
        System.out.println("Abs(-5): " + result2);
        System.out.println("Sqrt(9): " + result3);
        System.out.println("Round(3.14): " + result4);
        System.out.println("Ceil(3.14): " + result5);
        System.out.println("Floor(3.99): " + result6);
        System.out.println("Max(10,20): " + result7);
        System.out.println("Min(10,20): " + result8);
    }
}
