package java_essentials.Car;

public class ArrayCar {
    String model;
    String color;

    ArrayCar(String model, String color) {
        this.model = model;
        this.color = color;
    }

    void drive() {
        System.out.println("You drive the " + this.color + " " + this.model);
    }
}
