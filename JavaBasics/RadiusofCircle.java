package java_essentials.JavaBasics;

import java.util.Scanner;

/**
 * RadiusofCircle.java
 *
 * Calculates circumference, area, and volume of a circle/sphere
 * based on the user-provided radius.
 */

public class RadiusofCircle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double radius;
        double circumference;
        double area;
        double volume;

        // Get radius from user
        System.out.print("Enter the radius: ");
        radius = sc.nextDouble();

        // Calculate circumference
        circumference = 2 * Math.PI * radius;
        System.out.printf("The circumference is: %.1f\n", circumference);

        // Calculate area
        area = Math.PI * Math.pow(radius, 2);
        System.out.printf("The area is: %.1f\n", area);

        // Calculate volume of sphere
        volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
        System.out.printf("The volume is: %.1f\n", volume);

        sc.close();
    }
}
