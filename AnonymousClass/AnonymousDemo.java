package java_essentials.AnonymousClass;

/**
 * Demonstrates anonymous classes and overriding behavior.
 */
public class AnonymousDemo {

    public static void main(String[] args) {

        // Standard Dog object
        Dog dog1 = new Dog();

        // Anonymous Dog subclass with custom speak() behavior
        Dog dog2 = new Dog() {
            @Override
            void speak() {
                System.out.println("Anonymous Dog: Scooby dooby do, Where are you?");
            }
        };

        // Custom subclass instance
        TalkingDog tdog = new TalkingDog();

        // Calling speak() for all instances
        dog1.speak();
        dog2.speak();
        tdog.speak();
    }
}
