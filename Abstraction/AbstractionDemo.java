package java_essentials.Abstraction;

/**
 * Demonstrates abstraction using shapes.
 */
public class AbstractionDemo {

    public static void main(String[] args) {

        Shape circle = new Circle(3);
        Shape rectangle = new Rectangle(4, 5);
        Shape triangle = new Triangle(6, 7);

        circle.display();

        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rectangle.area());
        System.out.println("Triangle area: " + triangle.area());
    }
}
