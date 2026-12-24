
package librarymanagementsystem;

import java.util.Scanner;
import book.*;
import member.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.LinkedHashMap;

import book.BookServices;
import book.BookIssue;
import book.BookReturn;
import member.MemberServices;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating objects
        BookServices bs = new BookServices(sc);

        MemberServices ms = new MemberServices(sc);

        // Shared transaction history
        LinkedList<LinkedHashMap<String,ArrayList<Integer>>> transactionHistory =
            new LinkedList<LinkedHashMap<String,ArrayList<Integer>>>();

        // Creating BookIssue object
        BookIssue bi = new BookIssue(
            bs.getBooks(),
            ms.getMembers(),
            transactionHistory,
            sc
        );

        // Creating BookReturn object
        BookReturn br = new BookReturn(
            bs.getBooks(),
            ms.getMembers(),
            transactionHistory,
            sc
        );

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Book Management");
            System.out.println("2. Member Management");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display All Issued Books");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    int bookChoice;

                    do {

                        System.out.println("\n--- BOOK MANAGEMENT ---");

                        System.out.println("1. Add Book");
                        System.out.println("2. Display Books");
                        System.out.println("3. Search Book");
                        System.out.println("4. Delete Book");
                        System.out.println("5. Back to Main Menu");

                        System.out.println("Enter choice:");
                        bookChoice = sc.nextInt();

                        switch(bookChoice) {

                            case 1:
                                bs.addBook();
                                break;

                            case 2:
                                bs.displayBooks();
                                break;

                            case 3:
                                bs.search();
                                break;

                            case 4:
                                bs.deleteBook();
                                break;

                            case 5:
                                System.out.println("Returning to main menu.");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while(bookChoice != 5);

                    break;

                case 2:

                    int memberChoice;

                    do {

                        System.out.println("\n--- MEMBER MANAGEMENT ---");

                        System.out.println("1. Register New Member");
                        System.out.println("2. Display All Members");
                        System.out.println("3. Search Member");
                        System.out.println("4. Update Member");
                        System.out.println("5. Delete Member");
                        System.out.println("6. Back to Main Menu");

                        System.out.println("Enter choice:");
                        memberChoice = sc.nextInt();

                        switch(memberChoice) {

                            case 1:
                                ms.addNewMember();
                                break;

                            case 2:
                                ms.displayAllMembers();
                                break;

                            case 3:
                                ms.search();
                                break;

                            case 4:
                                ms.updateMember();
                                break;

                            case 5:
                                ms.deleteMember();
                                break;

                            case 6:
                                System.out.println("Returning to main menu.");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while(memberChoice != 6);

                    break;

                case 3:

                    bi.issueBook();
                    break;

                case 4:

                    br.returnBook();
                    break;

                case 5:

                    bi.allIssuedBooks();
                    break;

                case 6:

                    bi.historyOfBook();
                    break;

                case 7:

                    System.out.println(
                        "Thank you for using Library Management System!"
                    );

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while(choice != 7);

        sc.close();
    }
}
