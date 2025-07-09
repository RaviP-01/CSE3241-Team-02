package osucheckpoint04;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class BookMenu {

    public static void main(String[] args) {
        // Create a Scanner to read user input
        Scanner sc = new Scanner(System.in);

        // Connect to the SQLite database using DBUtil
        Connection conn = DBUtil.connect();

        int choice = -1; // Initialize the user's menu choice

        // Display the menu until the user chooses to exit (choice 0)
        do {
            // Print the main book menu options
            System.out.println("\n===== BOOK MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Edit Book Status");
            System.out.println("3. Delete Book");
            System.out.println("4. Search Books by Title");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            // Read the user's menu choice
            choice = sc.nextInt();
            sc.nextLine(); // Clear the newline character from the input buffer

            // Handle the user's menu choice
            switch (choice) {
                case 1:
                    // Call method to add a new book
                    Book.addBook(conn, sc);
                    break;
                case 2:
                    // Call method to edit a book's status
                    Book.editBook(conn, sc);
                    break;
                case 3:
                    // Call method to delete a book by Book ID or ISBN
                    Book.deleteBook(conn, sc);
                    break;
                case 4:
                    // Call method to search for books by title
                    Book.searchBooks(conn, sc);
                    break;
                case 0:
                    // Exit the program
                    System.out.println("Exiting Book Menu... Goodbye!");
                    break;
                default:
                    // Handle invalid menu input
                    System.out.println("Invalid option. Try again.");
            }
        } while (choice != 0); // Loop until user selects 0 to exit

        // Close the database connection when done
        try {
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Close the scanner to prevent resource leaks
        sc.close();
    }
}
