package java_essentials.JavaBasics;

/**
 * VarArgs.java
 *
 * Demonstrates the use of variable-length arguments (varargs)
 * to accept an arbitrary number of parameters.
 */
public class VarArgs {

    public static void main(String[] args) {

        double avg = average(
                1, 2, 3, 4, 5, 4, 5, 6, 7,
                8776, 6, 46, 4, 5, 435, 34, 1000, 12
        );

        System.out.println("Average: " + avg);
    }

    /**
     * Calculates the average of any number of double values.
     *
     * @param numbers variable number of double values
     * @return the average, or 0 if no values are provided
     */
    static double average(double... numbers) {

        if (numbers.length == 0) {
            return 0;
        }

        double sum = 0;
        for (double number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }
}
