
package book;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Iterator;

public class BookServices {

    Scanner sc;
    public BookServices(Scanner sc) {
    	this.sc = sc;
    }

    ArrayList<Book> books = new ArrayList<Book>();

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void addBook() {

        System.out.println("Enter the number of books to add:");
        int numberOfBooks = sc.nextInt();
        sc.nextLine();

        if(numberOfBooks <= 0) {
            System.out.println("Enter a valid number of books.");
            return;
        }

        for(int i = 0; i < numberOfBooks; i++) {

            System.out.println("Enter ID of the book:");
            int id = sc.nextInt();
            sc.nextLine();

            // Check duplicate book ID
            boolean exists = false;

            for(Book b : books) {
                if(b.getBookid() == id) {
                    exists = true;
                    break;
                }
            }

            if(exists) {
                System.out.println("Book ID already exists.");
                i--;
                continue;
            }

            System.out.println("Enter Name of the book:");
            String name = sc.nextLine();

            if(name.trim().isEmpty()) {
                System.out.println("Book name cannot be empty.");
                i--;
                continue;
            }

            System.out.println("Enter Price of book:");
            double price = sc.nextDouble();
            sc.nextLine();

            if(price < 0) {
                System.out.println("Price cannot be negative.");
                i--;
                continue;
            }

            String status = "Available";

            Book book = new Book(id, name, price, status);

            books.add(book);

            System.out.println("Book added successfully!");
        }
    }

    public void displayBooks() {

        System.out.println("Details of all the books:");

        if(books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        for(Book i : books) {
            System.out.println(i);
        }
    }

    public void search() {

        System.out.println("Search using -");
        System.out.println("1. Book ID");
        System.out.println("2. Book Name");

        int ch = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        if(ch == 1) {

            System.out.println("Enter book ID to search:");
            int id = sc.nextInt();

            for(Book i : books) {

                if(id == i.getBookid()) {

                    System.out.println(i);
                    found = true;
                    break;
                }
            }

            if(!found) {
                System.out.println("No book found on the entered ID.");
            }
        }

        else if(ch == 2) {

            System.out.println("Enter Book Name to search:");
            String name = sc.nextLine();

            for(Book i : books) {

                if(name.equalsIgnoreCase(i.getBookName())) {

                    System.out.println(i);
                    found = true;
                }
            }

            if(!found) {
                System.out.println("No book found with the entered name.");
            }
        }

        else {
            System.out.println("Invalid choice!");
        }
    }

    public void deleteBook() {

        System.out.println("Enter book ID to delete:");
        int id = sc.nextInt();

        Iterator<Book> itr = books.iterator();

        while(itr.hasNext()) {

            Book b = itr.next();

            if(id == b.getBookid()) {

                if(b.getBookStatus().equalsIgnoreCase("Issued")) {

                    System.out.println(
                        "Cannot delete an issued book."
                    );

                    return;
                }

                itr.remove();

                System.out.println(
                    "Book successfully removed from the system."
                );

                return;
            }
        }

        System.out.println("Book ID not found.");
    }
}
