package java_essentials.GETSET;

/* Car class demonstrating encapsulation with getters and setters */
public class Car {

    private String model;
    private String color;
    private int year;
    private int price;

    Car(int year, String model, String color, int price) {
        this.year = year;
        this.model = model;
        this.color = color;
        this.price = price;
    }

    // Getters
    public String getModel() {
        return this.model;
    }

    public int getYear() {
        return this.year;
    }

    public int getPrice() {
        return this.price;
    }

    public String getColor() {
        return this.color;
    }

    // Setters
    public void setColor(String color) {
        this.color = color;
    }

    public void setPrice(int price) {
        if (price < 0) {
            System.out.println("ERROR: Price cannot be less than 0");
        } else {
            this.price = price;
        }
    }
}
