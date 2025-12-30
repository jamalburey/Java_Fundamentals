package java_essentials.Threading;

// Runnable implementation for single-thread timer
public class MyRunnable implements Runnable {
    @Override
    public void run(){
        for (int i = 0; i <= 5; i++){
            try{
                Thread.sleep(1000); // Sleep for 1 second
            } catch(InterruptedException e){
                System.out.println("Thread was interrupted");
            }

            if (i == 5){
                System.out.println("Times up!");
                System.exit(0); // Exit program if time is up
            }
        }
    }
}
