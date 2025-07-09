package osucheckpoint04;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Book {

    // Adds a new book by inserting into BookMeta and BookCopy tables
    public static void addBook(Connection conn, Scanner sc) {
        try {
            // Collect metadata inputs
            System.out.print("Enter 10-digit ISBN: ");
            String isbn = sc.nextLine();
            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();
            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();
            System.out.print("Enter Publisher: ");
            String publisher = sc.nextLine();
            System.out.print("Enter Publication Year: ");
            int year = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            // Collect copy-specific inputs
            System.out.print("Enter Book ID: ");
            String bookId = sc.nextLine();
            System.out.print("Enter Weight (optional): ");
            String weightStr = sc.nextLine();
            Float weight = weightStr.isEmpty() ? null : Float.parseFloat(weightStr);
            System.out.print("Enter Dimensions (optional): ");
            String dimensions = sc.nextLine();
            System.out.print("Enter Book Status: ");
            String status = sc.nextLine();
            System.out.print("Enter Branch ID: ");
            String branchId = sc.nextLine();
            System.out.print("Enter Last Circulation Date (MM/DD/YYYY or leave blank for NULL): ");
            String lastDateInput = sc.nextLine().trim();
            String lastDate = null;

            if (!lastDateInput.isEmpty()) {
                try {
                    String[] parts = lastDateInput.split("/");
                    if (parts.length == 3) {
                        String mm = parts[0];
                        String dd = parts[1];
                        String yyyy = parts[2];
                        lastDate = String.format("%s-%02d-%02d", yyyy, Integer.parseInt(mm), Integer.parseInt(dd));
                    } else {
                        System.out.println("Invalid date format. Expected MM/DD/YYYY.");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid date format.");
                    lastDate = null;
                }
            }

            // Insert metadata into BookMeta if not already there
            String metaSql = "INSERT OR IGNORE INTO BookMeta (ISBN, Title, Author, Publisher, Publication_Year, Category) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement metaStmt = conn.prepareStatement(metaSql)) {
                metaStmt.setString(1, isbn);
                metaStmt.setString(2, title);
                metaStmt.setString(3, author);
                metaStmt.setString(4, publisher);
                metaStmt.setInt(5, year);
                metaStmt.setString(6, category);
                metaStmt.executeUpdate();
            }

            // Insert the physical copy info into BookCopy
            String copySql = "INSERT INTO BookCopy (Book_ID, ISBN, Weight, Dimensions, Book_Status, Branch_ID, Last_Circulation_Date) VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement copyStmt = conn.prepareStatement(copySql)) {
                copyStmt.setString(1, bookId);
                copyStmt.setString(2, isbn);
                if (weight != null) copyStmt.setFloat(3, weight); else copyStmt.setNull(3, java.sql.Types.REAL);
                copyStmt.setString(4, dimensions.isEmpty() ? null : dimensions);
                copyStmt.setString(5, status);
                copyStmt.setString(6, branchId);
                if (lastDate != null) copyStmt.setString(7, lastDate); else copyStmt.setNull(7, java.sql.Types.VARCHAR);
                copyStmt.executeUpdate();
            }

            System.out.println("Book added to BookMeta and BookCopy.");

        } catch (SQLException e) {
            System.out.println("Failed to add book.");
            e.printStackTrace();
        }
    }

    // Edits the status of a specific book copy using its Book_ID
    public static void editBook(Connection conn, Scanner sc) {
        System.out.print("Enter Book ID to edit: ");
        String bookId = sc.nextLine();
        System.out.print("Enter new Status: ");
        String newStatus = sc.nextLine();

        String sql = "UPDATE BookCopy SET Book_Status = ? WHERE Book_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newStatus);
            pstmt.setString(2, bookId);
            int rows = pstmt.executeUpdate();
            System.out.println("Book status updated. Rows affected: " + rows);
        } catch (SQLException e) {
            System.out.println("Failed to update book.");
            e.printStackTrace();
        }
    }

    // Deletes a book either by Book_ID or by ISBN
    public static void deleteBook(Connection conn, Scanner sc) {
        System.out.print("Enter Book ID (leave blank to delete by ISBN): ");
        String bookId = sc.nextLine().trim();

        if (!bookId.isEmpty()) {
            // Delete using Book ID
            String getISBN = "SELECT ISBN FROM BookCopy WHERE Book_ID = ?";
            String deleteCopy = "DELETE FROM BookCopy WHERE Book_ID = ?";
            String countCopies = "SELECT COUNT(*) FROM BookCopy WHERE ISBN = ?";
            String deleteMeta = "DELETE FROM BookMeta WHERE ISBN = ?";

            try (PreparedStatement isbnStmt = conn.prepareStatement(getISBN)) {
                isbnStmt.setString(1, bookId);
                ResultSet rs = isbnStmt.executeQuery();

                if (rs.next()) {
                    String isbn = rs.getString("ISBN");

                    // Delete the specific copy
                    try (PreparedStatement deleteStmt = conn.prepareStatement(deleteCopy)) {
                        deleteStmt.setString(1, bookId);
                        int rows = deleteStmt.executeUpdate();
                        System.out.println("BookCopy deleted. Rows affected: " + rows);
                    }

                    // If no other copies exist for this ISBN, delete the metadata too
                    try (PreparedStatement countStmt = conn.prepareStatement(countCopies)) {
                        countStmt.setString(1, isbn);
                        ResultSet countRs = countStmt.executeQuery();
                        if (countRs.next() && countRs.getInt(1) == 0) {
                            try (PreparedStatement deleteMetaStmt = conn.prepareStatement(deleteMeta)) {
                                deleteMetaStmt.setString(1, isbn);
                                deleteMetaStmt.executeUpdate();
                                System.out.println("BookMeta deleted (no more copies exist)." );
                            }
                        }
                    }

                } else {
                    System.out.println("No book found with that Book ID.");
                }

            } catch (SQLException e) {
                System.out.println("Failed to delete by Book ID.");
                e.printStackTrace();
            }

        } else {
            // Delete using ISBN
            System.out.print("Enter ISBN to delete all copies and metadata: ");
            String isbn = sc.nextLine().trim();

            String deleteCopies = "DELETE FROM BookCopy WHERE ISBN = ?";
            String deleteMeta = "DELETE FROM BookMeta WHERE ISBN = ?";

            try (PreparedStatement copyStmt = conn.prepareStatement(deleteCopies)) {
                copyStmt.setString(1, isbn);
                int copyRows = copyStmt.executeUpdate();
                System.out.println("BookCopy rows deleted: " + copyRows);

                try (PreparedStatement metaStmt = conn.prepareStatement(deleteMeta)) {
                    metaStmt.setString(1, isbn);
                    int metaRows = metaStmt.executeUpdate();
                    System.out.println("BookMeta rows deleted: " + metaRows);
                }

            } catch (SQLException e) {
                System.out.println("Failed to delete by ISBN.");
                e.printStackTrace();
            }
        }
    }

    // Searches for books by partial title match
    public static void searchBooks(Connection conn, Scanner sc) {
        System.out.print("Enter title to search: ");
        String title = sc.nextLine();

        String sql = "SELECT m.Title, m.Author, c.Book_ID, c.Book_Status, c.Branch_ID " +
                     "FROM BookMeta m JOIN BookCopy c ON m.ISBN = c.ISBN " +
                     "WHERE m.Title LIKE ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + title + "%");
            ResultSet rs = pstmt.executeQuery();

            System.out.println("Search Results:");
            while (rs.next()) {
                System.out.println("Book ID: " + rs.getString("Book_ID") +
                                   ", Title: " + rs.getString("Title") +
                                   ", Author: " + rs.getString("Author") +
                                   ", Status: " + rs.getString("Book_Status") +
                                   ", Branch ID: " + rs.getString("Branch_ID"));
            }
        } catch (SQLException e) {
            System.out.println("Failed to search books.");
            e.printStackTrace();
        }
    }
}
