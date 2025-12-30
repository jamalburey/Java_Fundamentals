package java_essentials.JavaBasics;

import java.util.Scanner;

/**
 * Variables.java
 *
 * Demonstrates variable declaration, user input,
 * and basic arithmetic operations in Java.
 */
public class Variables {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("= AREA CALCULATOR =");

        System.out.print("Enter the width: ");
        double width = sc.nextDouble();

        System.out.print("Enter the height: ");
        double height = sc.nextDouble();

        double area = width * height;

        System.out.println("The area is: " + area + " cm²");

        sc.close();
    }
}
