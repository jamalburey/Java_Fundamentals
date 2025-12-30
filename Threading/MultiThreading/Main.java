package java_essentials.Threading.MultiThreading;

/* Multithreading = Enables a program to run multiple threads concurrently.
                    Thread = A set of instructions that run independently.
                    Useful for background tasks or time-consuming operations.
*/

public class Main {
    public static void main(String[] args){

        Thread thread1 = new Thread(new MyRunnable("PING"));
        Thread thread2 = new Thread(new MyRunnable("PONG"));

        System.out.println("GAME START!");

        thread1.start();
        thread2.start();

        try{
            thread1.join(); // Wait for thread1 to finish
            thread2.join(); // Wait for thread2 to finish
        } catch(InterruptedException e){
            System.out.println("Main thread was interrupted!");
        }

        System.out.println("GAME OVER!");
    }
}
