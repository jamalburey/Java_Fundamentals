package java_essentials.Interfaces;

/* Rabbit is a prey */
public class Rabbit implements Prey {

    @Override
    public void flee() {
        System.out.println("Rabbit is hopping away for its life...");
    }
}
