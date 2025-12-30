package java_essentials.Aggregation;

/**
 * Represents a Book entity.
 */
public class Book {

    String title;
    int pages;

    Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    String displayInfo() {
        return "The book \"" + title + "\" has " + pages + " pages.";
    }
}
