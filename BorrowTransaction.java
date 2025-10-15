package libraryManagement;
import java.time.LocalDate;

public class BorrowTransaction {
	private static int counter = 1;
    private int transactionId;
    private Member member;
    private Book book;
    private LocalDate borrowDate;

    public BorrowTransaction(Member member, Book book) {
        this.transactionId = counter++;
        this.member = member;
        this.book = book;
        this.borrowDate = LocalDate.now();
    }

    public void printReceipt() {
        System.out.println("\nBorrow Receipt:");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Member: " + member.getName());
        System.out.println("Book: " + book.getTitle());
        System.out.println("Date: " + borrowDate);
    }
}
