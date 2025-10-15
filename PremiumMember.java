package libraryManagement;

public class PremiumMember extends Member {
    public PremiumMember(int memberId, String name) {
        super(memberId, name);
    }

    @Override
    public boolean canBorrow() {
        return borrowedBooks.size() < 5; // premium can borrow more
    }

}
