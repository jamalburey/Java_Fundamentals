package java_essentials.Generics;

/* Box<T> = A generic class that can hold any type of item */
public class Box<T> {

    private T item; // T = placeholder type

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return this.item;
    }
}
