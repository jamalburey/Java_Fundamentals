package java_essentials.JavaBasics;

import java.util.Scanner;

/**
 * WeightConversionProgram.java
 *
 * Converts weight between pounds (lbs) and kilograms (kg).
 */
public class WeightConversionProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Weight Conversion Calculator!");
        System.out.println("--------------------------------------------");
        System.out.println("1. Convert pounds (lbs) to kilograms (kg)");
        System.out.println("2. Convert kilograms (kg) to pounds (lbs)");
        System.out.print("Please choose an option (1 or 2): ");

        int choice = sc.nextInt();
        double weight;

        if (choice == 1) {
            System.out.print("Enter the weight in pounds (lbs): ");
            weight = sc.nextDouble();

            double kilograms = weight * 0.453592;
            System.out.printf("Weight in kilograms: %.2f kg\n", kilograms);

        } else if (choice == 2) {
            System.out.print("Enter the weight in kilograms (kg): ");
            weight = sc.nextDouble();

            double pounds = weight * 2.20462;
            System.out.printf("Weight in pounds: %.2f lbs\n", pounds);

        } else {
            System.out.println("Invalid choice. Please restart the program.");
        }

        sc.close();
    }
}
