package java_essentials.JavaBasics;

/**
 * VariableScope.java
 *
 * Demonstrates local vs class-level (static) variable scope in Java.
 */
public class VariableScope {

    // Class-level (static) variables
    static int z = 3;
    static int c = 4;

    public static void main(String[] args) {

        int x = 1; // Local variable to main()

        System.out.println("x in main(): " + x);
        doSomething();
        System.out.println("c (class-level): " + c);
    }

    static void doSomething() {

        int x = 2; // Local variable to doSomething()

        System.out.println("x in doSomething(): " + x);
        System.out.println("z (class-level): " + z);
    }
}
