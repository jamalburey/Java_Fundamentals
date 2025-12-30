package java_essentials.Aggregation;

/**
 * Demonstrates aggregation in Java.
 */
public class AggregationDemo {

    public static void main(String[] args) {

        // Aggregation:
        // A Library "has" Books, but Books can exist independently.

        Book book1 = new Book("Harry Potter", 213);
        Book book2 = new Book("The Two Towers", 352);
        Book book3 = new Book("Return of the King", 1002);

        Book[] books = { book1, book2, book3 };

        Library library = new Library("Common Library", 1961, books);
        library.displayInfo();
    }
}
