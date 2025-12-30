package java_essentials.Interfaces;

/* Hawk is a predator */
public class Hawk implements Predator {

    @Override
    public void hunt() {
        System.out.println("Hawk is seeing its next meal...");
    }
}
