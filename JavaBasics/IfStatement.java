package java_essentials.JavaBasics;

import java.util.Scanner;

public class IfStatement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter your name: ");
        String name = sc.nextLine();

        System.out.print("Please enter your age: ");
        int age = sc.nextInt();

        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = sc.nextBoolean();

        // NAME CHECK
        if (name.isEmpty()) {
            System.out.println("You didn't enter your name!");
        } else {
            System.out.println("Hello " + name + "!");
        }

        // AGE CHECK
        if (age < 0) {
            System.out.println("You haven't been born yet!");
        } else if (age == 0) {
            System.out.println("You are a baby!");
        } else if (age >= 65) {
            System.out.println("You are a senior!");
        } else if (age >= 18) {
            System.out.println("You are an adult!");
        } else {
            System.out.println("You are a child!");
        }

        // STUDENT CHECK
        if (isStudent) {
            System.out.println("You are a student!");
        } else {
            System.out.println("You are NOT a student!");
        }

        sc.close();
    }
}
