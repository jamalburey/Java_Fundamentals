package java_essentials.Aggregation;

/**
 * Represents a Library that contains books.
 * Demonstrates aggregation (has-a relationship).
 */
public class Library {

    String name;
    int year;
    Book[] books;

    Library(String name, int year, Book[] books) {
        this.name = name;
        this.year = year;
        this.books = books;
    }

    void displayInfo() {
        System.out.println("Library: " + name + " (Established " + year + ")");
        System.out.println("Books available:");

        for (Book book : books) {
            System.out.println("- " + book.displayInfo());
        }
    }
}
