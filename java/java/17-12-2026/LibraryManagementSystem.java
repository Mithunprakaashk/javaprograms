
class Book {

    static int totalBooks = 0;

    String isbn;
    String title;
    String author;

    static {
        System.out.println("Library Management System is Ready");
        System.out.println("-------------------------");
    }

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;

        totalBooks++;
    }

    void displayDetails() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("-------------------------");
    }

    static int getTotalBooks() {
        return totalBooks;
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Book b1 = new Book("101", "Java Programming", "James");
        Book b2 = new Book("102", "Python Programming", "Guido");
        Book b3 = new Book("103", "C Programming", "Dennis");

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();

        System.out.println("Total Books: " + Book.getTotalBooks());
    }
}
