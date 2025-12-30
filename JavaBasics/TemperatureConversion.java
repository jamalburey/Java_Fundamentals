package java_essentials.JavaBasics;

import java.util.Scanner;

public class TemperatureConversion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter the temperature: ");
        double temp = sc.nextDouble();

        System.out.print("Convert to Celsius or Fahrenheit? (C/F): ");
        String unit = sc.next().trim().toUpperCase();

        double convertedTemp;

        if (unit.equals("C")) {
            // Convert Fahrenheit to Celsius
            convertedTemp = (temp - 32) * 5 / 9;
            System.out.printf("%.2f°F equals %.2f°C\n", temp, convertedTemp);
        } else if (unit.equals("F")) {
            // Convert Celsius to Fahrenheit
            convertedTemp = (temp * 9 / 5) + 32;
            System.out.printf("%.2f°C equals %.2f°F\n", temp, convertedTemp);
        } else {
            System.out.println("Invalid unit! Please enter 'C' or 'F'.");
        }

        sc.close();
    }
}
