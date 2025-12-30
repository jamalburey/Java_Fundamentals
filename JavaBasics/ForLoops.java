package java_essentials.JavaBasics;

import java.util.Scanner;

public class ForLoops {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        // First for loop: Countdown from 10
        int start = 10;
        System.out.println("Countdown from " + start + ":");
        for (int i = start; i > 0; i--) {
            System.out.println(i);
            Thread.sleep(1000); // 1 second delay
        }
        System.out.println("HAPPY NEW YEAR!");

        // Second for loop: Repeat a message
        System.out.print("Enter how many times you want the loop to run: ");
        int max = sc.nextInt();
        for (int i = 1; i <= max; i++) {
            System.out.println("This loop has run " + i + " times");
        }

        // Third for loop: Countdown in seconds
        System.out.print("Enter how many seconds to count down from: ");
        int seconds = sc.nextInt();
        for (int i = seconds; i > 0; i--) {  // Fixed loop condition
            System.out.println(i);
            Thread.sleep(1000); // 1 second delay
        }
        System.out.println("Countdown complete!");

        sc.close();
    }
}
