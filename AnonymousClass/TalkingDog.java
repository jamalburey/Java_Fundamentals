package java_essentials.AnonymousClass;

/**
 * A subclass of Dog with custom speaking behavior.
 */
public class TalkingDog extends Dog {

    @Override
    void speak() {
        System.out.println("TalkingDog: Scooby dooby do, Where are you?");
    }
}
