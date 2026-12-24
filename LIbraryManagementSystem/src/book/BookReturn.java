
package book;

import member.Member;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.LinkedHashMap;

public class BookReturn {

    Scanner sc ;
    ArrayList<Book> books;
    ArrayList<Member> members;

    LinkedList<LinkedHashMap<String,ArrayList<Integer>>> transactionHistory;

    public BookReturn(ArrayList<Book> books,
                      ArrayList<Member> members,
                      LinkedList<LinkedHashMap<String,ArrayList<Integer>>> transactionHistory,
                      Scanner sc) {

        this.books = books;
        this.members = members;
        this.transactionHistory = transactionHistory;
        this.sc = sc;
    }

    public void returnBook() {

        System.out.println("Enter member ID:");
        int mId = sc.nextInt();

        Member selectedMember = null;

        // Find the member
        for(Member m : members) {

            if(m.getMemberId() == mId) {
                selectedMember = m;
                break;
            }
        }

        if(selectedMember == null) {

            System.out.println("Member not found.");
            return;
        }

        System.out.println("Enter book ID to return:");
        int id = sc.nextInt();

        // Check whether the member actually borrowed this book
        if(!selectedMember.getBookIDs().contains(id)) {

            System.out.println(
                "This member has not borrowed this book."
            );

            return;
        }

        Book selectedBook = null;

        // Find the book
        for(Book b : books) {

            if(b.getBookid() == id) {
                selectedBook = b;
                break;
            }
        }

        if(selectedBook == null) {

            System.out.println("Book not found.");
            return;
        }

        if(!selectedBook.getBookStatus().equalsIgnoreCase("Issued")) {

            System.out.println("Book is not currently issued.");
            return;
        }

        // Change book status
        selectedBook.setBookStatus("Available");

        // Remove book ID from the particular member
        selectedMember.getBookIDs().remove(Integer.valueOf(id));

        // Decrease number of issued books
        selectedMember.setNumberOfBooksIssued(
            selectedMember.getNumberOfBooksIssued() - 1
        );

        // Record return transaction
        LinkedHashMap<String, ArrayList<Integer>> transaction =
            new LinkedHashMap<String, ArrayList<Integer>>();

        ArrayList<Integer> returnedBookIDs = new ArrayList<Integer>();

        returnedBookIDs.add(id);

        transaction.put(
            "Returned by Member ID: " + mId,
            returnedBookIDs
        );

        transactionHistory.add(transaction);

        System.out.println("Book returned successfully!");
        System.out.println("Updated member details:");
        System.out.println(selectedMember);
    }

    public void searchBook() {

        System.out.println("Select how you want to search the book:");
        System.out.println("1. ID");
        System.out.println("2. Title");
        System.out.println("3. Exit");

        int ch = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        switch(ch) {

            case 1:

                System.out.println("Enter ID of the book to search:");
                int id = sc.nextInt();

                for(Book b : books) {

                    if(id == b.getBookid()) {

                        System.out.println(b);
                        found = true;
                        break;
                    }
                }

                if(!found) {
                    System.out.println("Book ID not found.");
                }

                break;

            case 2:

                System.out.println("Enter Title of the book to search:");
                String title = sc.nextLine();

                for(Book b : books) {

                    if(title.equalsIgnoreCase(b.getBookName())) {

                        System.out.println(b);
                        found = true;
                        break;
                    }
                }

                if(!found) {
                    System.out.println("Book title not found.");
                }

                break;

            case 3:
                return;

            default:
                System.out.println("Enter a valid choice only!");
        }
    }

    public void searchMember() {

        System.out.println("Enter member name to search:");
        String memberName = sc.nextLine();

        boolean found = false;

        for(Member m : members) {

            if(memberName.equalsIgnoreCase(m.getMemberName())) {

                System.out.println(m);
                found = true;
            }
        }

        if(!found) {
            System.out.println("Member not found.");
        }
    }

    public void displayTransactionHistory() {

        if(transactionHistory.isEmpty()) {

            System.out.println("No transaction history available.");
            return;
        }

        System.out.println("Transaction History:");

        for(LinkedHashMap<String,ArrayList<Integer>> transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}
