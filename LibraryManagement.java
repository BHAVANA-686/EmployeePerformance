import java.util.*;

class Book {
    String title;
    String author;
    int availableCopies;
    int borrowedCount;

    Book(String title, String author, int availableCopies, int borrowedCount) {
        this.title = title;
        this.author = author;
        this.availableCopies = availableCopies;
        this.borrowedCount = borrowedCount;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book[] books = new Book[n];

        // Input book details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Book " + (i + 1));

            System.out.print("Title: ");
            String title = sc.nextLine();

            System.out.print("Author: ");
            String author = sc.nextLine();

            System.out.print("Available Copies: ");
            int available = sc.nextInt();

            System.out.print("Borrowed Count: ");
            int borrowed = sc.nextInt();
            sc.nextLine();

            books[i] = new Book(title, author, available, borrowed);
        }

        // Find the most borrowed book
        Book mostBorrowed = books[0];
        for (int i = 1; i < n; i++) {
            if (books[i].borrowedCount > mostBorrowed.borrowedCount) {
                mostBorrowed = books[i];
            }
        }

        // Calculate total available books
        int totalAvailable = 0;
        for (Book b : books) {
            totalAvailable += b.availableCopies;
        }

        // Sort books by popularity (Borrowed Count - Descending)
        Arrays.sort(books, (b1, b2) ->