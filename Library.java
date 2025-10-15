package libraryManagement;
import java.util.*;

public class Library {
	private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addBook(Book b) { books.add(b); }
    public void addMember(Member m) { members.add(m); }

    public Book findBook(int id) {
        for (Book b : books) if (b.getBookId() == id) return b;
        return null;
    }

    public Member findMember(int id) {
        for (Member m : members) if (m.getMemberId() == id) return m;
        return null;
    }

    public void displayBooks() {
        System.out.println("\nAvailable Books:");
        for (Book b : books) {
            System.out.println(b.getBookId() + " - " + b.getTitle() +
                               " (" + b.getStock() + " available)");
        }
    }
}
