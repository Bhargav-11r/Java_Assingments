package member;

import java.util.Scanner;
import java.util.Iterator;



//import book.Book;

import java.util.ArrayList;

public class MemberServices {
	
	Scanner sc = new Scanner(System.in);
	ArrayList<Member> members = new ArrayList<Member>();
	public ArrayList<Member> getMembers(){
		return members;
	}
	ArrayList<Integer> bookIds = new ArrayList<Integer>();
	public ArrayList<Integer> getIdOfBooks() {
		return bookIds;
	}
	
	public void addNewMember() {
		System.out.println("Enter member ID :");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name :");
		String name = sc.nextLine();
//		System.out.println("Status of the member will be updated at the time of book issuance.");
//    	String status = null;
		System.out.println("Number of books Issued \"Borrowed\" \"Returned will be updated at the time fo book issue or return");
		int numberOfBooks = 0;
		System.out.println("Book IDs will be added at time of book issuance or Book return.");
		
		Member member = new Member(id,name,/*status,*/numberOfBooks,bookIds);
		members.add(member);
	}
	public void displayAllMembers() {
		for(Member i : members) {
			System.out.println(i);
		}
	}
	public void search() {
		System.out.println("Search using -\n1.Member ID\n2.Member Name");
		int ch = sc.nextInt();
		sc.nextLine();
		boolean found = false;
		if(ch == 1) {
			System.out.println("EnterMember ID to search :");
			int id = sc.nextInt();
			for(Member i : members) {
				if(id == i.getMemberId()) {
					System.out.println(i);
					found = true;
					break;
				}
			}
			if(!found) {
				System.out.println("Id not found");
			}
		}
		
		else if(ch == 2) {
			System.out.println("Enter member Name to search :");
			String name = sc.nextLine();
			for(Member i : members) {
				if(name.equalsIgnoreCase(i.getMemberName())) {
					System.out.println(i);
					found = true;
					break;
					
				}
			}
			if(!found) {
				System.out.println("Id not found");
			}
		}
	}
	
	public void updateMember() {
		System.out.println("Enter the id of the member to update :");
		int id = sc.nextInt();
		boolean found = false;
		for(Member i : members) {
			if(id == i.getMemberId()) {
				found = true;
				System.out.println("Select the field to update -");
				System.out.println("1. Member Name");
				System.out.println("2. Exit");
				int ch = sc.nextInt();
				sc.nextLine();
				switch(ch){
				case 1 :
					System.out.println("Enter new name-");
					String name = sc.nextLine();
					i.setMemberName(name);
					break;
				
				case 2:
					return;
				default:
					System.out.println("invalid choices !");
					
				}
			}
		}
		if(!found) {
			System.out.println("No member with the ID found ");
		}
		
	}
	
	public void deleteMember() {

	    System.out.println("Deleting members who have not borrowed any books:");

	    Iterator<Member> itr = members.iterator();

	    while(itr.hasNext()) {

	        Member m = itr.next();

	        if(m.getNumberOfBooksIssued() == 0) {
	            itr.remove();
	        }
	    }

	    System.out.println("Deletion completed!");
	}
}


