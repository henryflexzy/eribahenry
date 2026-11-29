class Book {
    String title;
    String author;
    String ISBN;
    boolean availability;

    // Constructor
    Book(String title, String author, String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.availability = true;
    }

    public void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
        System.out.println("Available: " + availability);
    }
}

class Library {

    Book[] books;
    int count = 0;

    // Constructor
    Library(int size) {
        books = new Book[size];
    }

    // Add book
    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
        } else {
            System.out.println("Library is full.");
        }
    }

    // Borrow book
    public void borrow(String isbn) {

        for (int i = 0; i < count; i++) {

            if (books[i].ISBN.equals(isbn)) {

                if (books[i].availability) {
                    books[i].availability = false;
                    System.out.println("Book borrowed successfully.");
                } else {
                    System.out.println("Book is not available.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Return book
    public void giveBack(String isbn) {

        for (int i = 0; i < count; i++) {

            if (books[i].ISBN.equals(isbn)) {

                if (!books[i].availability) {
                    books[i].availability = true;
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book was not borrowed.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Display all books
    public void displayBooks() {

        for (int i = 0; i < count; i++) {
            System.out.println("\nBook " + (i + 1));
            books[i].display();
        }
    }
}

public class Task67 {
    public static void main(String[] args) {

        // Create library
        Library library = new Library(5);

        // Create books
        Book b1 = new Book(
            "Java Programming",
            "James Gosling",
            "101"
        );

        Book b2 = new Book(
            "Python Basics",
            "John Smith",
            "102"
        );

        // Add books to library
        library.addBook(b1);
        library.addBook(b2);

        System.out.println("AVAILABLE BOOKS:");
        library.displayBooks();

        // Borrow a book
        System.out.println("\nBORROWING BOOK:");
        library.borrow("101");

        library.displayBooks();

        // Return the book
        System.out.println("\nRETURNING BOOK:");
        library.giveBack("101");

        library.displayBooks();
    }
}