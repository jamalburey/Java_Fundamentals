package java_essentials.String;

// Main class to test the Car class
public class Main {
    public static void main(String[] args){

        Car car1 = new Car("Chervrolet", "Corvette", 2025, "Blue");
        Car car2 = new Car("Ford", "F250", 2023, "Matte Black");

        // Print car objects using overridden toString()
        System.out.println(car2);
        System.out.println(car1);
    }
}
