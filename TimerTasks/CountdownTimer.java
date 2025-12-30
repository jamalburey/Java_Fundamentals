package java_essentials.TimerTasks;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

/* Countdown Timer = Uses java.util.Timer and TimerTask to run scheduled tasks at fixed intervals.
   Demonstrates how to create a simple countdown timer in Java.
*/

public class CountdownTimer {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of seconds to countdown from: ");
        int response = sc.nextInt();

        Timer timer = new Timer();

        // Create an anonymous TimerTask
        TimerTask task = new TimerTask() {

            int count = response;

            @Override
            public void run() {
                System.out.println(count);
                count--;

                if(count < 0) {
                    System.out.println("HAPPY NEW YEAR!");
                    timer.cancel(); // Stop the timer
                }
            }
        };

        // Schedule the task to run every 1 second, starting immediately
        timer.scheduleAtFixedRate(task, 0, 1000);

        sc.close();
    }
}
