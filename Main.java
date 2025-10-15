package libraryManagement;
import java.util.Scanner;
import java.time.LocalDate;
public class Main {
	public static void main(String[] args) {
		Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Available Books");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    Author a = new Author("Unknown", "none@mail.com");
                    Book b = new Book(library.hashCode(), title, a, 3);
                    library.addBook(b);
                    System.out.println("Book Added!");
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();
                    System.out.print("Premium? (y/n): ");
                    char type = sc.next().charAt(0);
                    Member m = (type == 'y') ? new PremiumMember(library.hashCode(), name)
                                             : new Member(library.hashCode(), name);
                    library.addMember(m);
                    System.out.println("Member Added!");
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    int mid = sc.nextInt();
                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();
                    Member mem = library.findMember(mid);
                    Book book = library.findBook(bid);
                    if (mem != null && book != null && book.isAvailable() && mem.canBorrow()) {
                        book.borrowBook();
                        mem.borrowBook(book);
                        BorrowTransaction bt = new BorrowTransaction(mem, book);
                        bt.printReceipt();
                    } else {
                        System.out.println("Cannot borrow (check stock or member limit).");
                    }
                    break;

                case 4:
                    System.out.print("Enter Member ID: ");
                    int mid2 = sc.nextInt();
                    System.out.print("Enter Book ID: ");
                    int bid2 = sc.nextInt();
                    Member mem2 = library.findMember(mid2);
                    Book book2 = library.findBook(bid2);
                    if (mem2 != null && book2 != null) {
                        book2.returnBook();
                        mem2.returnBook(book2);
                        ReturnTransaction rt = new ReturnTransaction(book2, LocalDate.now().minusDays(10), LocalDate.now(),
                                (mem2 instanceof PremiumMember));
                        rt.printReceipt();
                    } else {
                        System.out.println("Invalid return.");
                    }
                    break;

                case 5:
                    library.displayBooks();
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
	}

}
