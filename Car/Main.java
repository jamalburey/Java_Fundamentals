package java_essentials.Car;

public class Main {
    public static void main(String[] args) {
        // Create an array of cars
        ArrayCar car1 = new ArrayCar("Mustang", "Blue");
        ArrayCar car2 = new ArrayCar("Lamborghini", "Blue");
        ArrayCar car3 = new ArrayCar("Corvette", "Blue");

        ArrayCar[] cars = {car1, car2, car3};

        // Drive each car
        for (ArrayCar car : cars) {
            car.drive();
        }

        // Change color of all cars
        for (ArrayCar car : cars) {
            car.color = "Black";
        }

        System.out.println();

        for (ArrayCar car : cars) {
            car.drive();
        }
    }
}
