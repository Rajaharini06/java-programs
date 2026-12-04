
class Report {
    String title;
    String author;
    int pages;
    String format;
    String colour;

    Report(String title) {
        this(title, "Unknown");
    }

    Report(String title, String author) {
        this(title, author, 10);
    }

    Report(String title, String author, int pages) {
        this(title, author, pages, "PDF");
    }

    Report(String title, String author, int pages, String format) {
        this(title, author, pages, format, "Black");
    }

    Report(String title, String author, int pages,
           String format, String colour) {

        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    void display() {
        System.out.println(title + " " + author + " "
                + pages + " " + format + " " + colour);
    }

    public static void main(String[] args) {
        Report r = new Report("Java", "Harini", 20, "PDF", "Blue");
        r.display();
    }
}
