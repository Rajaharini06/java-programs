
class LibraryItem {
    int id, year;
    String title;
    static int count = 0;

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println(id + " " + title + " " + year);
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book(int id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book() {
        this(0, "Unknown", 0, "Unknown", 0);
    }

    Book(Book b) {
        this(b.id, b.title, b.year, b.author, b.pages);
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author + ", Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year, String author,
                  int pages, int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = restricted;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }
}

class Magazine extends LibraryItem {
    int issue;
    String publisher;

    Magazine(int id, String title, int year, int issue, String publisher) {
        super(id, title, year);
        this.issue = issue;
        this.publisher = publisher;
    }

    double lateFee(int days) {
        return days;
    }

    void display() {
        super.display();
        System.out.println("Issue: " + issue + ", Publisher: " + publisher);
    }
}

public class Main10 {
    public static void main(String[] args) {

        LibraryItem[] items = {
            new Book(1, "Java", 2025, "James", 300),
            new ReferenceBook(2, "Science", 2024, "John", 500, 2, true),
            new Magazine(3, "Tech World", 2026, 10, "ABC"),
            new Book()
        };

        for (LibraryItem item : items) {
            item.display();
            System.out.println("Late Fee: Rs." + item.lateFee(5));
            System.out.println();
        }

        System.out.println("Total Items: " + LibraryItem.count);
    }
}
