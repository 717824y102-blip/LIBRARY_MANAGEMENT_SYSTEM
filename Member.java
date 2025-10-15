package libraryManagement;
import java.util.ArrayList;
import java.util.List;

public class Member {
	protected int memberId;
    protected String name;
    protected List<Book> borrowedBooks = new ArrayList<>();

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }

    public boolean canBorrow() {
        return borrowedBooks.size() < 3; // limit for normal members
    }

    public void borrowBook(Book book) { borrowedBooks.add(book); }
    public void returnBook(Book book) { borrowedBooks.remove(book); }

}
