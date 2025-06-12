import java.util.*;
// This class represents a member of the library with basic details.
// It provides methods to manage members, books, and loan orders in a library system.
// It includes functionalities to add, view, edit, and delete members and books,
// as well as to process loan orders including creating new orders, returning books, and scheduling drone deliveries.
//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
public class LibrarySystem {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Member> members = new ArrayList<>();
    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<LoanOrder> orders = new ArrayList<>();

    /*
     * The main method serves as the entry point of the program.
     * It displays the main menu and allows the user to choose between managing members,
     * managing books, processing orders, see reports and analytics or exiting the system.
     * It continues to prompt until the user chooses to exit.
     */
    public static void main(String[] args) {
        while (true){
            System.out.println("==== MAIN MENU ====");
            System.out.println("1. Manage Member");
            System.out.println("2. Manage Book");
            System.out.println("3. Process Order");
            System.out.println("4. Reports and Analytics");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline character
            switch (choice) {
                case 1: manageMembers(); break;
                case 2: manageBook(); break;
                case 3: orderMenu(); break;
                case 4: reportMenu(); break;
                case 5: System.out.println("Exiting the system. Goodbye!"); return;
                default: System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /*
     * This method manages the member operations such as adding a new member.
     * It allows the user to input member details and adds them to the member list.
     * It also provides options to view, edit, and delete members.
     * The method uses a switch-case structure to handle different operations.
     */
    static void manageMembers() {
        System.out.println("==== MANAGE MEMBER ====");
        System.out.println("1. Add Member");
        System.out.println("2. View Members");
        System.out.println("3. Edit Member");
        System.out.println("4. Delete Member");
        System.out.println("5. Return to main menu");
        System.out.print("Enter your choice: ");
        int option = sc.nextInt();
        sc.nextLine(); // Consume newline character
        
        switch (option) {
            case 1:
                System.out.print("Enter Member ID: ");
                String memberId = sc.nextLine();
                System.out.print("Enter First Name: ");
                String firstName = sc.nextLine();
                System.out.print("Enter Last Name: ");
                String lastName = sc.nextLine();
                members.add(new Member(memberId, firstName, lastName));
                System.out.println("Member added successfully.");
                break;
            case 2:
                System.out.println("Current Members:");
                for (Member member : members) {
                    System.out.println(member);
                }
                break;
            case 3:
                System.out.print("Enter Member ID to edit: ");
                String editId = sc.nextLine();
                for (Member member : members) {
                    if (member.memberId.equals(editId)) {
                        System.out.print("Enter new First Name: ");
                        member.firstName = sc.nextLine();
                        System.out.print("Enter new Last Name: ");
                        member.lastName = sc.nextLine();
                        System.out.println("Member updated successfully.");
                        break;
                    }
                }
                break;
            case 4:
                System.out.print("Enter Member ID to delete: ");
                String deleteId = sc.nextLine();
                members.removeIf(member -> member.memberId.equals(deleteId));
                System.out.println("Member deleted successfully.");
                break;
            case 5:
                return;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    /*
     * This method manages the book operations such as adding a new book.
     * It allows the user to input book details and adds them to the book list.
     * It also provides options to view, edit, and delete books.
     * The method uses a switch-case structure to handle different operations.
     */
    static void manageBook() {
        System.out.println("==== MANAGE BOOK ====");
        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.println("3. Edit Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Return to main menu");
        System.out.print("Enter your choice: ");
        int option = sc.nextInt();
        sc.nextLine(); // Consume newline character

        switch (option) {
            case 1:
                System.out.print("Enter Book ID: ");
                String bookId = sc.nextLine();
                System.out.print("Enter Title: ");
                String title = sc.nextLine();
                System.out.print("Enter Author: ");
                String author = sc.nextLine();
                books.add(new Book(bookId, title, author));
                System.out.println("Book added successfully.");
                break;
            case 2:
                System.out.println("Current Books:");
                for (Book book : books) {
                    System.out.println(book);
                }
                break;
            case 3:
                System.out.print("Enter Book ID to edit: ");
                String editId = sc.nextLine();
                for (Book book : books) {
                    if (book.bookId.equals(editId)) {
                        System.out.print("Enter new Title: ");
                        book.title = sc.nextLine();
                        System.out.print("Enter new Author: ");
                        book.author = sc.nextLine();
                        System.out.println("Book updated successfully.");
                        break;
                    }
                }
                break;
            case 4:
                System.out.print("Enter Book ID to delete: ");
                String deleteId = sc.nextLine();
                books.removeIf(book -> book.bookId.equals(deleteId));
                System.out.println("Book deleted successfully.");
                break;
            case 5:
                return;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
    
    // This method processes loan orders, allowing the user to create new orders,
    // return borrowed books, assign drones for delivery, and schedule drone pickups.
    static void orderMenu() {
        
        while(true) {
            System.out.println("==== PROCESS ORDER ====");
            System.out.println("1. Create new loan order");
            System.out.println("2. Return a borrowed book");
            System.out.println("3. Assign a drone for delivery");
            System.out.println("4. Schedule a drone pickup");
            System.out.println("5. Return to main menu");
            System.out.print("Enter your choice: ");
            int option = sc.nextInt();
            sc.nextLine(); // Consume newline character

            switch (option) {
                case 1:
                    System.out.print("Enter Order ID: ");
                    String orderId = sc.nextLine();
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();
                    System.out.print("Enter Book ID: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter Loan Date (YYYY-MM-DD): ");
                    String loanDate = sc.nextLine();
                    System.out.print("Enter Return Date (YYYY-MM-DD): ");
                    String dueDate = sc.nextLine();
                    orders.add(new LoanOrder(orderId, memberId, bookId, loanDate, dueDate));
                    System.out.println("New loan order created successfully.");
                    break;
                case 2:
                    System.out.print("Enter Order ID: ");
                    String returnOrderId = sc.nextLine();
                    System.out.print("Enter Return Date (YYYY-MM-DD): ");
                    String returnDate = sc.nextLine();
                    System.out.print("Return Method (drone/drop-off): ");
                    String returnMethod = sc.nextLine();
                    System.out.println("Book returned successfully.");
                    break;
                case 3:
                    System.out.print("Enter Order ID: ");
                    String assignOrderId = sc.nextLine();
                    System.out.print("Enter Drone ID: ");
                    String droneId = sc.nextLine();
                    System.out.print("Enter Estimated Delivery Window: ");
                    String deliveryWindow = sc.nextLine();
                    System.out.println("Drone assigned for delivery successfully.");
                    break;
                case 4:
                    System.out.print("Enter Order ID: ");
                    String pickupOrderId = sc.nextLine();
                    System.out.print("Enter Pickup Location: ");
                    String pickupLocation = sc.nextLine();
                    System.out.print("Enter Pickup Date/Time: ");
                    String pickupTime = sc.nextLine();
                    System.out.println("Drone pickup scheduled successfully.");
                    break;
                case 5:
                    return;
                
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /*
     * This method displays the report menu, allowing the user to view various reports
     * such as member activity, book availability, and loan order statistics.
     * It provides options to generate reports based on different criteria.
     */
    static void reportMenu() {
        System.out.println("==== REPORTS & ANALYTICS ====");
        System.out.println("1. View book circulation rankings");
        System.out.println("2. Generate drone utilization report");
        System.out.println("3. View member activity summary");
        System.out.println("4. List all overdue loans");
        System.out.println("5. Generate feedback summary");
        System.out.println("6. Return to main menu");
        System.out.print("Enter your choice: ");
        int option = sc.nextInt();
        sc.nextLine();
        switch (option) {
            case 1:
                System.out.println("Generating book circulation rankings...");
                // Logic to generate book circulation rankings
                break;
            case 2:
                System.out.println("Generating drone utilization report...");
                // Logic to generate drone utilization report
                break;
            case 3:
                System.out.println("Viewing member activity summary...");
                // Logic to view member activity summary
                break;
            case 4:
                System.out.println("Listing all overdue loans...");
                // Logic to list all overdue loans
                break;
            case 5:
                System.out.println("Generating feedback summary...");
                // Logic to generate feedback summary
                break;
            case 6:
                return;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
}
