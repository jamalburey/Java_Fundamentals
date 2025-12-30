package java_essentials.TimerTasks;

import java.util.Timer;
import java.util.TimerTask;

/* Timer & TimerTask Example:
   Timer = Schedules tasks to run at specific times or repeatedly
           Useful for notifications, scheduled updates, repetitive actions
   TimerTask = Represents the task executed by the Timer
               Extend TimerTask and override the run() method
*/

public class Main {
    public static void main(String[] args) {

        Timer timer = new Timer();

        // Create an anonymous TimerTask
        TimerTask task = new TimerTask() {

            int count = 3; // Number of times to run the task

            @Override
            public void run() {
                System.out.println("Hello");
                count--;

                if (count <= 0) {
                    System.out.println("Task Completed!");
                    timer.cancel(); // Stop the timer
                }
            }
        };

        // Schedule the task: delay = 0 ms, repeat every 1000 ms (1 second)
        timer.schedule(task, 0, 1000);
    }
}
