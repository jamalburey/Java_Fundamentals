package java_essentials.JavaBasics;

public class NestedIf {

    public static void main(String[] args) {

        // ===========================
        // VARIABLES
        // ===========================
        boolean isStudent = true;
        boolean isSenior = true;

        double price = 9.99;

        // ===========================
        // NESTED IF LOGIC
        // ===========================
        if (isStudent) {
            if (isSenior) {
                System.out.println("You get a senior discount of 20%");
                System.out.println("You get a student discount of 10%");
                price *= 0.7;  // combined discount
            } else {
                System.out.println("You get a student discount of 10%");
                price *= 0.9;
            }
        } else if (isSenior) {
            System.out.println("You get a senior discount of 20%");
            price *= 0.8;
        } else {
            // No discount
            price *= 1;
        }

        System.out.printf("The price of the ticket is: $%.2f%n", price);
    }
}
