package java_essentials.Generics;

/* Product<T, U> = A generic class with two type parameters */
public class Product<T, U> {

    private T item;
    private U price;

    Product(T item, U price) {
        this.item = item;
        this.price = price;
    }

    public T getItem() {
        return this.item;
    }

    public U getPrice() {
        return this.price;
    }
}
