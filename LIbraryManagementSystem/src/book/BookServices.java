package book;
import java.util.Scanner;
import java.util.ArrayList;

public class BookServices {
	
	Scanner sc = new Scanner(System.in);
    ArrayList<Book> books = new ArrayList<Book>();
	public ArrayList<Book> getBooks(){
		return books;
	}
	public void addBook() {
		System.out.println("Enter the number if books to add to the system :");
		int numberOfBooks = sc.nextInt();
		sc.nextLine();
		for(int i=0 ; i<numberOfBooks ; i++) {
			System.out.println("Enter ID of the book :");
			int id = sc.nextInt();
			System.out.println("Enter Name of the book :");
			String name = sc.nextLine();
			System.out.println("Enter Price of book :");
			double price = sc.nextDouble();
			System.out.println("Book Status will change from \"Available\" to (\"Issued\"/\"Borrowed\"/\"Return\")");
			String status = "Available";
			
			Book book = new Book(id,name,price,status);
			books.add(book);
		}
	}
	public void displayBooks() {
		System.out.println("Details of all the books :");
		for(Book i: books) {
			System.out.println(i);
		}
	}
	public void search() {
		System.out.println("Search using -\n1.Book ID\n2.Book Name");
		int ch = sc.nextInt();
		if(ch == 1) {
			System.out.println("Enter book ID to search :");
			int id = sc.nextInt();
			for(Book i : books) {
				if(id == i.getBookid()) {
					i.toString();
					break;
				}
				else {
					System.out.println("No book found on the entered ID");
				}
			}
		}
		else if(ch == 2) {
			System.out.println("Enter Book Name to search :");
			String name = sc.nextLine();
			for(Book i : books) {
				if(name == i.getBookName()) {
					System.out.println(i);
					break;
				}
			}
		}
	}
	
	public void deleteBook() {
		System.out.println("Enter book ID to delete book :");
		int id = sc.nextInt();
		for(Book i : books) {
			if(id == i.getBookid()) {
				books.remove(i);
				System.out.println("Book successfully removed from the system");
				break;
			}
			else {
				System.out.println("Book ID not found.");
			}
		}
	}

}
