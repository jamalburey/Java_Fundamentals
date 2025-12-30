package java_essentials.Generics;

public class Main {
    public static void main(String[] args) {

        /* Generics = Allows classes, interfaces, or methods to work with different data types.
                      Type parameters (T, U) are replaced with concrete types when used. */

        Box<Integer> box = new Box<>();
        Product<String, Double> product1 = new Product<>("Apple", 0.50);
        Product<String, Integer> product2 = new Product<>("Movie Ticket", 15);

        box.setItem(12);

        System.out.println("Product 1: " + product1.getItem() + ", Price: $" + product1.getPrice());
        System.out.println("Product 2: " + product2.getItem() + ", Price: $" + product2.getPrice());
        System.out.println("Box contains: " + box.getItem());
    }
}
