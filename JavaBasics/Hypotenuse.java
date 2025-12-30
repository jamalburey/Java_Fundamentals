package java_essentials.JavaBasics;

import java.util.Scanner;

public class Hypotenuse {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter the length of the triangle: ");
        double length = sc.nextDouble();

        System.out.print("Please enter the height of the triangle: ");
        double height = sc.nextDouble();

        // Pythagoras theorem: hypotenuse = sqrt(length^2 + height^2)
        double hypotenuse = Math.sqrt(Math.pow(length, 2) + Math.pow(height, 2));

        System.out.printf("The hypotenuse is: %.2f cm%n", hypotenuse);

        sc.close();
    }
}
