// LoanOrder.java
// This class represents a loan order in the library system, including details about the order, member, and book.
public class LoanOrder {
    
    public String orderID;
    public String memberID;
    public String bookID;
    public String loanDate;
    public String returnDate;

    public LoanOrder(String orderID, String memberID, String bookID, String loanDate, String returnDate) {
        this.orderID = orderID;
        this.memberID = memberID;
        this.bookID = bookID;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
    }

    public String toString() {
        return "Order ID: " + orderID + ", Member ID: " + memberID + ", Book ID: " + bookID +
               ", Loan Date: " + loanDate + ", Return Date: " + returnDate;
    }

}
