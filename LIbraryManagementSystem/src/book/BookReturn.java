package book;
import member.Member;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class BookReturn {
	Scanner sc = new Scanner(System.in);
	ArrayList<Book> books;
	ArrayList<Member> members;
	LinkedHashMap<String,ArrayList> history;
	LinkedList<LinkedHashMap> transactionHistory = new LinkedList<LinkedHashMap>();
	public LinkedList<LinkedHashMap> getTransactionHistory(){
		return transactionHistory;
	}
	public BookReturn(ArrayList<Book> books,ArrayList<Member> members,LinkedHashMap<String,ArrayList> history){
		this.books = books;
		this.members = members;
		this.history = history;
	}
	
	public void searhBook() {
		System.out.println("Select how you want to search the book :");
		System.out.println("1.Id\n2.Title\n3.Exit");
		
		int ch = sc.nextInt();
		sc.nextLine();
		switch(ch) {
		case 1:
		System.out.println("Enter Id of the book to search :");
		int id = sc.nextInt();
		
		for(Book b : books) {
			if(id == b.getBookid()) {
				if(b.getBookStatus().equalsIgnoreCase("Issued")){
				System.out.println(b);
				}
				else {
					System.out.println("Book already returned.");
				}
			}
		}
		break;
		
		case 2:
		System.out.println("Enter Title of the book to search :");
		String title = sc.nextLine();
		
		for(Book b : books) {
			if(title.equalsIgnoreCase(b.getBookName())) {
				if(b.getBookStatus().equalsIgnoreCase("Issued")){
				System.out.println(b);
				}
				else {
					System.out.println("Book already returned.");
				}
			}
		}
		
		break;
		
		case 3:
			return;
		default:
			System.out.println("Enter the valid choce only!");
	}
	}
	
	public void searchMember() {
		System.out.println("Enter member name to search:");
		String memberName = sc.nextLine();
		for(Member m : members) {
			if(memberName.equalsIgnoreCase(m.getMemberName())) {
				System.out.println(m);
			}
		}
	}

}
