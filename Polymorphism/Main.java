package java_essentials.Polymorphism;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /* 
        Polymorphism = "POLY" = "MANY", "MORPH" = "SHAPE"
        Objects can be treated as other objects (subclass objects as superclass references)
        Demonstrates runtime polymorphism and interface polymorphism.
        */

        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();

        VehicleInterface[] vehicles = {car, bike, boat};
        for (VehicleInterface vehicle : vehicles) {
            vehicle.go();  // Calls method dynamically
        }

        // Runtime Polymorphism with Animals
        Scanner sc = new Scanner(System.in);
        Animal animal;

        System.out.print("\nPlease select an Animal: (1 = Dog | 2 = Cat): ");
        int choice = sc.nextInt();

        if (choice == 1) {
            animal = new Dog();
            animal.speak();
        } else {
            animal = new Cat();
            animal.speak();
        }

        sc.close();
    }
}
