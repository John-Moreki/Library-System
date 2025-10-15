import java.util.ArrayList;
import java.util.Scanner;


//book class to reprsent a book
class Book {
    String title;
    String author;
    boolean isAvailable;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    void displayInfo() {
        System.out.println("Title: " + title + " | Author: " + author + " | " + (isAvailable ? "Available" : "Borrowed"));
    }

}

//  library class to manage books.
class Library {
    private ArrayList<Book> books = new ArrayList<>();

    void addBook(String title, String author) {
        books.add(new Book(title, author));
        System.out.println("Book added successfully.");
    }


    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }

        System.out.println("\n--- Book List ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.print((i + 1) + ". ");
            books.get(i).displayInfo();
        }
    }

    void borrowBook(int index) {
        if (index < 1 || index > books.size()) {
            System.out.println("Invalid book number.");
            return;
        }

        Book book = books.get(index - 1);
        if (book.isAvailable) {
            book.isAvailable = false;
            System.out.println("You borrowed \"" + book.title + "\"");
        } else {
            System.out.println("Sorry, this book is already borrowed.");
        }
    }


    void returnBook(int index) {
        if (index < 1 || index > books.size()) {
            System.out.println("Invalid book number.");
            return;
        }

        Book book = books.get(index - 1);
        if (!book.isAvailable) {
            book.isAvailable = true;
            System.out.println("You returned \"" + book.title + "\"");
        } else {
            System.out.println("This book was not borrowed.");
        }
    }
}

//main class
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            choice = scanner.nextInt();
            scanner.nextLine();  //   consume newline


            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter author name: ");
                    String author = scanner.nextLine();

                    library.addBook(title, author);
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    library.displayBooks();
                    System.out.print("Enter book number to borrow: ");
                    int borrowIndex = scanner.nextInt();
                    library.borrowBook(borrowIndex);
                    break;

                case 4:
                    library.displayBooks();
                    System.out.print("Enter book number to return: ");
                    int returnIndex = scanner.nextInt();
                    library.returnBook(returnIndex);
                    break;

                case 5:
                    System.out.println("Exiting Library System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);

        
        scanner.close();
    }
}
