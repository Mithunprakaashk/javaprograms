package inheritance;


class LibraryItem {
    int itemId;
    String title;

    LibraryItem(int itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }

    LibraryItem(LibraryItem l) {
        this.itemId = l.itemId;
        this.title = l.title;
    }

    void display() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Title: " + title);
    }
}

class Book extends LibraryItem {
    String author;
    double price;

    Book(int itemId, String title, String author, double price) {
        super(itemId, title);
        this.author = author;
        this.price = price;
    }

    Book(Book b) {
        super(b);
        this.author = b.author;
        this.price = b.price;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}

public class Main10 {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Programming", "James", 500);

        System.out.println("Original Book");
        b1.display();

        Book b2 = new Book(b1);

        System.out.println("\nCopied Book");
        b2.display();
    }
}
