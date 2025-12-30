package java_essentials.String;

// Car class demonstrating the use of .toString() method
public class Car {

    // Fields
    private String make;
    private String model;
    private int year;
    private String color;

    // Constructor
    public Car(String make, String model, int year, String color){
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
    }

    // Override toString() to provide a meaningful string representation
    @Override
    public String toString(){
        return this.color + " " + this.year + " " + this.make + " " + this.model;
    }
}
