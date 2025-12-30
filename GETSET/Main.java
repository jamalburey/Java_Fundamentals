package java_essentials.GETSET;

public class Main {
    public static void main(String[] args) {

        /* Getters & Setters:
           - Protect object data and add rules for accessing/modifying fields
           - GETTERS = make a field readable
           - SETTERS = make a field writeable */

        Car car = new Car(2022, "Chevrolet Silverado 1500", "Black", 30000);

        // Using setters
        car.setPrice(-10); // Invalid, triggers error
        car.setColor("Blue");

        // Using getters
        System.out.println(car.getYear() + " " + car.getColor() + " " +
                           car.getModel() + " for $" + car.getPrice());
    }
}
