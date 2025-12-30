package java_essentials.Composition;

public class Car {

    String model;
    int year;
    Engine engine;

    Car(String model, int year, String engineType) {
        this.model = model;
        this.year = year;
        this.engine = new Engine(engineType); // Composition: Car has an Engine
    }

    void start() {
        this.engine.start(); // Delegate start to engine
        System.out.println("Engine is running!");
    }
}
