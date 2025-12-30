package java_essentials.Threading;

import java.util.Scanner;

/* Threading = Allows a program to run multiple tasks simultaneously.
               Improves performance for time-consuming operations
               such as File I/O, network communication, or background tasks.
*/

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        // Runnable implementation
        MyRunnable run = new MyRunnable();
        Thread thread = new Thread(run);
        thread.setDaemon(true); // Daemon thread ends when main thread ends
        thread.start();

        System.out.println("You have 5 seconds to enter your name!");
        System.out.print("Please enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello " + name);

        sc.close();
    }
}
