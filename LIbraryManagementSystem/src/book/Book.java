package book;

public class Book {
	private int bookid;
	private String bookName;
	private double price;
	private String bookStatus;
	
	public Book(int bookid, String bookName, double price, String bookStatus) {
		super();
		this.bookid = bookid;
		this.bookName = bookName;
		this.price = price;
		this.bookStatus = bookStatus;
	}
	
	
	public int getBookid() {
		return bookid;
	}
	public void setBookid(int bookid) {
		this.bookid = bookid;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getBookStatus() {
		return bookStatus;
	}
	public void setBookStatus(String bookStatus) {
		this.bookStatus = bookStatus;
	}


	@Override
	public String toString() {
		return "Book [bookid=" + bookid + ", bookName=" + bookName + ", price=" + price + ", bookStatus=" + bookStatus
				+ "]";
	}
	
	
	

}
