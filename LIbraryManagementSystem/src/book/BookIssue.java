
package book;

import member.Member;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;

public class BookIssue {

    Scanner sc;

    ArrayList<Book> books;
    ArrayList<Member> members;

    LinkedList<LinkedHashMap<String,ArrayList<Integer>>> transactionHistory;

    public BookIssue(ArrayList<Book> books,
                     ArrayList<Member> members,
                     LinkedList<LinkedHashMap<String,ArrayList<Integer>>> transactionHistory,
                     Scanner sc) {

        this.books = books;
        this.members = members;
        this.transactionHistory = transactionHistory;
        this.sc = sc;
    }

    public void issueBook() {

        System.out.println("Enter the id of the member:");
        int mId = sc.nextInt();

        Member selectedMember = null;

        // Check whether member is registered
        for(Member m : members) {

            if(mId == m.getMemberId()) {
                selectedMember = m;
                break;
            }
        }

        if(selectedMember == null) {

            System.out.println(
                "The member is not registered. Please register first."
            );

            return;
        }

        System.out.println("Member is registered.");

        // Check maximum borrowing limit
        int alreadyIssued = selectedMember.getNumberOfBooksIssued();

        int remainingBooks = 2 - alreadyIssued;

        if(remainingBooks <= 0) {

            System.out.println(
                "Member has already issued the maximum number of books."
            );

            return;
        }

        System.out.println("Enter the number of books to issue:");
        int ch = sc.nextInt();

        if(ch <= 0 || ch > remainingBooks) {

            System.out.println(
                "You can issue only " + remainingBooks + " more book(s)."
            );

            return;
        }

        // Store successfully issued books in this transaction
        ArrayList<Integer> issuedBookIDs = new ArrayList<Integer>();

        for(int i = 1; i <= ch; i++) {

            System.out.println(
                "Enter book ID to check availability:"
            );

            int bid = sc.nextInt();

            boolean available = false;

            for(Book b : books) {

                if(bid == b.getBookid()) {

                    if(b.getBookStatus().equalsIgnoreCase("Available")) {

                        available = true;

                        System.out.println("Book is available.");

                        System.out.println(
                            "Issuing book to member with ID " + mId
                        );

                        b.setBookStatus("Issued");

                        // Add book ID to the particular member
                        selectedMember.getBookIDs().add(bid);

                        issuedBookIDs.add(bid);

                        // Update actual number of issued books
                        selectedMember.setNumberOfBooksIssued(
                            selectedMember.getNumberOfBooksIssued() + 1
                        );

                    }
                    else {

                        System.out.println(
                            "Book is not available to be issued."
                        );
                    }

                    break;
                }
            }

            if(!available) {

                boolean bookExists = false;

                for(Book b : books) {

                    if(bid == b.getBookid()) {
                        bookExists = true;
                        break;
                    }
                }

                if(!bookExists) {
                    System.out.println("Book ID not found.");
                }
            }
        }

        // Store transaction history
        if(!issuedBookIDs.isEmpty()) {

            LinkedHashMap<String, ArrayList<Integer>> transaction =
                new LinkedHashMap<String, ArrayList<Integer>>();

            transaction.put(
                "Member ID: " + mId,
                new ArrayList<Integer>(issuedBookIDs)
            );

            transactionHistory.add(transaction);

            System.out.println("Book issuing process completed.");
            System.out.println("Successfully issued books: " + issuedBookIDs);
        }
        else {

            System.out.println("No books were issued.");
        }
    }

    public void allIssuedBooks() {

        boolean found = false;

        System.out.println("All issued books:");

        for(Book b : books) {

            if(b.getBookStatus().equalsIgnoreCase("Issued")) {

                System.out.println(b);
                found = true;
            }
        }

        if(!found) {
            System.out.println("No books are currently issued.");
        }
    }

    public void historyOfBook() {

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
