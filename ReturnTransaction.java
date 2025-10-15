package libraryManagement;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class ReturnTransaction {
	private static int counter = 1;
    private int transactionId;
    private Book book;
    private LocalDate returnDate;
    private double fine;

    public ReturnTransaction(Book book, LocalDate borrowDate, LocalDate returnDate, boolean isPremium) {
        this.transactionId = counter++;
        this.book = book;
        this.returnDate = returnDate;

        long days = ChronoUnit.DAYS.between(borrowDate, returnDate);
        int limit = isPremium ? 14 : 7;  // premium gets more days
        fine = (days > limit) ? (days - limit) * 10 : 0;
    }

    public void printReceipt() {
        System.out.println("\nReturn Receipt:");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Book: " + book.getTitle());
        System.out.println("Return Date: " + returnDate);
        System.out.println("Fine: Rs." + fine);
    }
}
