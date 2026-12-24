
package member;

import java.util.Scanner;
import java.util.Iterator;
import java.util.ArrayList;

public class MemberServices {

    Scanner sc;
    public MemberServices(Scanner sc) {
    	this.sc = sc;
    }

    ArrayList<Member> members = new ArrayList<Member>();

    public ArrayList<Member> getMembers() {
        return members;
    }

    public void addNewMember() {

        System.out.println("Enter member ID :");
        int id = sc.nextInt();
        sc.nextLine();

        // Check duplicate member ID
        for(Member m : members) {
            if(m.getMemberId() == id) {
                System.out.println("Member ID already exists.");
                return;
            }
        }

        System.out.println("Enter Name :");
        String name = sc.nextLine();

        // Validate member name
        if(name.trim().isEmpty()) {
            System.out.println("Member name cannot be empty.");
            return;
        }

        int numberOfBooks = 0;

        // Each member gets their own book ID list
        Member member = new Member(id, name, numberOfBooks);

        members.add(member);

        System.out.println("Member registered successfully!");
    }

    public void displayAllMembers() {

        if(members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for(Member i : members) {
            System.out.println(i);
        }
    }

    public void search() {

        System.out.println("Search using -");
        System.out.println("1.Member ID");
        System.out.println("2.Member Name");

        int ch = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        if(ch == 1) {

            System.out.println("Enter Member ID to search :");
            int id = sc.nextInt();

            for(Member i : members) {
                if(id == i.getMemberId()) {
                    System.out.println(i);
                    found = true;
                    break;
                }
            }

            if(!found) {
                System.out.println("Member ID not found.");
            }
        }

        else if(ch == 2) {

            System.out.println("Enter member Name to search :");
            String name = sc.nextLine();

            for(Member i : members) {
                if(name.equalsIgnoreCase(i.getMemberName())) {
                    System.out.println(i);
                    found = true;
                }
            }

            if(!found) {
                System.out.println("Member name not found.");
            }
        }

        else {
            System.out.println("Invalid choice!");
        }
    }

    public void updateMember() {

        System.out.println("Enter the id of the member to update :");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for(Member i : members) {

            if(id == i.getMemberId()) {

                found = true;

                System.out.println("Select the field to update -");
                System.out.println("1. Member Name");
                System.out.println("2. Exit");

                int ch = sc.nextInt();
                sc.nextLine();

                switch(ch) {

                    case 1:

                        System.out.println("Enter new name-");
                        String name = sc.nextLine();

                        if(name.trim().isEmpty()) {
                            System.out.println("Name cannot be empty.");
                            return;
                        }

                        i.setMemberName(name);

                        System.out.println("Member updated successfully!");
                        break;

                    case 2:
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

                break;
            }
        }

        if(!found) {
            System.out.println("No member with the ID found.");
        }
    }

    public void deleteMember() {

        System.out.println("Enter member ID to delete:");
        int id = sc.nextInt();

        Iterator<Member> itr = members.iterator();

        while(itr.hasNext()) {

            Member m = itr.next();

            if(m.getMemberId() == id) {

                if(m.getNumberOfBooksIssued() == 0
                        && m.getBookIDs().isEmpty()) {

                    itr.remove();

                    System.out.println("Member deleted successfully!");
                }
                else {
                    System.out.println(
                        "Cannot delete member. Member has borrowed books."
                    );
                }

                return;
            }
        }

        System.out.println("Member ID not found.");
    }
}
