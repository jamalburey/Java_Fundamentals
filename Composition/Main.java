package java_essentials.Composition;

public class Main {
    public static void main(String[] args) {
        /*
        Composition = Represents a "part-of" relationship between objects.
        For example: an Engine is "part-of" a Car.
        Allows complex objects to be constructed from smaller objects.
        */

        Car car = new Car("Chevrolet Silverado", 2025, "Triton V8");

        System.out.println();
        System.out.println(car.year + " " + car.model + " with the " + car.engine.type + " Engine.");
        System.out.println();

        car.start();
    }
}
