package java_essentials.JavaBasics;

import java.util.Scanner;

public class EnhancedSwitches {

    public static void main(String[] args) {

        /* 
         * Enhanced switch in Java (Java 14+) allows cleaner syntax 
         * and avoids long if-else chains, improving readability
         */

        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter the day of the week: ");
        String day = sc.nextLine();

        switch (day) {
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> 
                System.out.println("It is a Weekday!");
            case "Saturday", "Sunday" -> 
                System.out.println("It is the Weekend!");
            default -> 
                System.out.println(day + " is not a valid day!");
        }

        sc.close();
    }
}
