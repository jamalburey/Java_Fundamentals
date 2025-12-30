package java_essentials.Abstraction;

/**
 * Abstract base class representing a shape.
 */
public abstract class Shape {

    // Abstract method (must be implemented)
    abstract double area();

    // Concrete method (inherited)
    void display() {
        System.out.println("This is a shape.");
    }
}
