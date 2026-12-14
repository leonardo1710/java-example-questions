package at.ac.hcw.q12_object_base_class;

import java.util.Objects;

/** Overrides the three most important methods inherited from Object. */
public class Book {

    private final String isbn;
    private final String title;

    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
    }

    /** Object's version prints ClassName@hashCode. This one is readable. */
    @Override
    public String toString() {
        return "Book[" + isbn + ", " + title + "]";
    }

    /** Object's version compares references (==). This one compares the ISBN. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Book other)) {
            return false;
        }
        return isbn.equals(other.isbn);
    }

    /** Must be overridden together with equals. Equal objects need equal hash codes. */
    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}
