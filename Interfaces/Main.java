package java_essentials.Interfaces;

/* Demonstrates usage of interfaces in Java */
public class Main {
    public static void main(String[] args) {

        /* Interface = A blueprint for a class that specifies 
                       a set of abstract methods that implementing classes 
                       MUST define. Supports multiple inheritance-like behavior. */

        Rabbit rabbit = new Rabbit();
        System.out.println();
        rabbit.flee();

        Hawk hawk = new Hawk();
        System.out.println();
        hawk.hunt();

        Fish fish = new Fish();
        System.out.println();
        fish.flee();
        fish.hunt();
    }
}
