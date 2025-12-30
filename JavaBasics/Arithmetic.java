package java_essentials.JavaBasics;

public class Arithmetic {

    public static void main(String[] args) {

        int x = 10;
        int y = 2;

        // Arithmetic operations
        int addition = x + y;
        int subtraction = x - y;
        int multiplication = x * y;
        int division = x / y;
        int modulus = y % x;

        System.out.println(addition);
        System.out.println(modulus);
        System.out.println(subtraction);
        System.out.println(division);
        System.out.println(modulus);
        System.out.println(multiplication);

        // Augmented Assignment Operators
        x = x + y;
        x %= y;

        /*
         * You can also use:
         * x += y
         * x -= y
         * x *= y
         * x /= y
         * x %= y
         */

        System.out.println(y);

        int a = 1;
        a++;
        a--;

        System.out.println(a);

        // PEMDAS Order of Operations
        /*
         * Please  - Parentheses
         * Excuse  - Exponents
         * My      - Multiplication
         * Dope    - Division
         * Ass     - Addition
         * Swag    - Subtraction
         *
         * Example:
         * double result = 3 + 4 / 4 * 12 - 18 % 7;
         */
    }
}
