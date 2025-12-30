package java_essentials.Interfaces;

/* A Fish can be both a prey and a predator */
public class Fish implements Prey, Predator {

    @Override
    public void flee() {
        System.out.println("Fish is swimming away for its life...");
    }

    @Override
    public void hunt() {
        System.out.println("Fish is hunting...");
    }
}
