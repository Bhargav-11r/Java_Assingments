package book;

import member.Member;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;

public class BookIssue {

	Scanner sc = new Scanner(System.in);
	ArrayList<Book> books;
	ArrayList<Member> members;
	LinkedHashMap<String,ArrayList> history;
	LinkedList<LinkedHashMap> transactionHistory;
	public LinkedHashMap<String,ArrayList> getHistory(){
		return history;
	}
	boolean available = false;
	boolean registered = false;
	ArrayList<Integer> idOfBooks;

	public BookIssue(ArrayList<Book> books, ArrayList<Member> members,ArrayList<Integer> idOfBooks,LinkedList<LinkedHashMap> transactionHistory) {
		this.books = books;
		this.members = members;
		this.idOfBooks = idOfBooks;
		this.transactionHistory = transactionHistory;
	}

	public void issueBook() {
		System.out.println("Enter the id of the member :");
		int mId = sc.nextInt();
		for (Member m : members) {
			if (mId == m.getMemberId()) {
				registered = true;
				break;
			}
		}
		if (!registered) {
			System.out.println("The member is not registered. Please register first to see books.");
			return;
		} else {
			System.out.println("Member is registered. Please proceed to the next step :");
			System.out.println("Enter the number of books to issue :");
			int ch = sc.nextInt();
			if (ch < 3) {

				for (int i = 1; i < ch; i++) {
					System.out.println("Check if the book is available.\nEnter book id to check:");
					int bid = sc.nextInt();
					sc.nextLine();
					for (Book b : books) {
						if (bid == b.getBookid()) {
							if (b.getBookStatus().equalsIgnoreCase("Available")) {
								available = true;
								System.out.println("Book is available.");
								System.out.println("Issueing the book to the member with id " + mId);
								b.setBookStatus("Issued");
								idOfBooks.add(bid);
								break;

							}
						}

					}
					if (!available) {
						System.out.println("Book is not available to be issued.");
					}

				}
				for(Member m : members) {
					if(mId == m.getMemberId()) {
						m.setNumberOfBooksIssued(ch);
						m.setBookIDs(idOfBooks);
						history.put(m.getMemberName(),idOfBooks);
						transactionHistory.add(history);
						break;
					}
				}
			}

		}
	}
	
	
	
	public void returnBook() {
		System.out.println("Enter the id the book to return :");
		int id = sc.nextInt();
		for (Member m : members) {
			for (Book b : books) {
				if (id == b.getBookid()) {
					if(b.getBookStatus().equalsIgnoreCase("Issued")) {
					b.setBookStatus("Available");
					int nob = m.getNumberOfBooksIssued()-1;
					m.setNumberOfBooksIssued(nob);
					idOfBooks.remove(id);
					history.put(m.getMemberName(),idOfBooks);
					}
				}

			}
		}
	}
	
	public void allIssuedBooks() {
		for(Book b: books) {
			if(b.getBookStatus().equalsIgnoreCase("Issued")) {
				System.out.println(b);
			}
		}
	}
	public void historyOfBook() {
		System.out.println(history);
	}
}
