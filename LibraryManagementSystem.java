import java.util.ArrayList;
import java.util.Scanner;

// Book class to store book details
class Book {
    int id;
    String title;
    String author;
    boolean isIssued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    void displayInfo() {
        System.out.println("Book ID: " + id);
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Status : " + (isIssued ? "Issued" : "Available"));
        System.out.println("-----------------------------------");
    }
}

// Main class
public class LibraryManagementSystem {
    private static ArrayList<Book> library = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    // Add a new book
    private static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        library.add(new Book(id, title, author));
        System.out.println("✅ Book added successfully!\n");
    }

    // View all books
    private static void viewBooks() {
        if (library.isEmpty()) {
            System.out.println("No books available in the library.\n");
            return;
        }

        System.out.println("\n----- Library Books -----");
        for (Book book : library) {
            book.displayInfo();
        }
    }

    // Search book by title
    private static void searchBook() {
        System.out.print("Enter Book Title to Search: ");
        sc.nextLine();
        String title = sc.nextLine();
        boolean found = false;

        for (Book book : library) {
            if (book.title.equalsIgnoreCase(title)) {
                book.displayInfo();
                found = true;
            }
        }

        if (!found)
            System.out.println("❌ Book not found.\n");
    }

    // Issue a book
    private static void issueBook() {
        System.out.print("Enter Book ID to Issue: ");
        int id = sc.nextInt();
        for (Book book : library) {
            if (book.id == id) {
                if (!book.isIssued) {
                    book.isIssued = true;
                    System.out.println("📘 Book issued successfully!\n");
                } else {
                    System.out.println("❌ Book is already issued.\n");
                }
                return;
            }
        }
        System.out.println("❌ Book not found.\n");
    }

    // Return a book
    private static void returnBook() {
        System.out.print("Enter Book ID to Return: ");
        int id = sc.nextInt();
        for (Book book : library) {
            if (book.id == id) {
                if (book.isIssued) {
                    book.isIssued = false;
                    System.out.println("✅ Book returned successfully!\n");
                } else {
                    System.out.println("❌ This book was not issued.\n");
                }
                return;
            }
        }
        System.out.println("❌ Book not found.\n");
    }

    // Delete a book
    private static void deleteBook() {
        System.out.print("Enter Book ID to Delete: ");
        int id = sc.nextInt();
        for (Book book : library) {
            if (book.id == id) {
                library.remove(book);
                System.out.println("🗑 Book deleted successfully!\n");
                return;
            }
        }
        System.out.println("❌ Book not found.\n");
    }

    // Main menu
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> searchBook();
                case 4 -> issueBook();
                case 5 -> returnBook();
                case 6 -> deleteBook();
                case 7 -> System.out.println("Exiting the system... Thank you!");
                default -> System.out.println("Invalid choice! Try again.\n");
            }
        } while (choice != 7);

        sc.close();
    }
}