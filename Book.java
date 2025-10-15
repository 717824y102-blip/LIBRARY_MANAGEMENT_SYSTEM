package libraryManagement;

public class Book {
	 private int bookId;
	    private String title;
	    private Author author;
	    private int stock;

	    public Book(int bookId, String title, Author author, int stock) {
	        this.bookId = bookId;
	        this.title = title;
	        this.author = author;
	        this.stock = stock;
	    }

	    public int getBookId() {
	    	return bookId;
	    	}
	    public String getTitle() {
	    	return title; 
	    	}
	    public Author getAuthor() {
	    	return author; 
	    	}
	    public int getStock() { 
	    	return stock;
	    	}
	    public boolean isAvailable() { 
	    	return stock > 0;
	}
	    public void borrowBook() { 
	    	if (stock > 0) stock--;
	    	}
	    public void returnBook() {
	    	stock++; 
	    	}
}
