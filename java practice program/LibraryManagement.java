
class LibraryManagement {

    int isbn;
    String title;
    String author;

    static int totalBooks = 0;

    // Static block
    static {
        System.out.println("Library System is Ready!");
        System.out.println();
    }

    LibraryManagement(int isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    static void displayCount() {
        System.out.println("Total Books: " + totalBooks);
    }

    public static void main(String[] args) {

        LibraryManagement b1 =
            new LibraryManagement(101, "Java Basics", "James");

        LibraryManagement b2 =
            new LibraryManagement(102, "Python Basics", "Guido");

        LibraryManagement b3 =
            new LibraryManagement(103, "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        LibraryManagement.displayCount();
    }
}
