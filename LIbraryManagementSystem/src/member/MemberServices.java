package member;

import java.util.Scanner;

import book.Book;

import java.util.ArrayList;

public class MemberServices {
	
	Scanner sc = new Scanner(System.in);
	ArrayList<Member> members = new ArrayList<Member>();
	
	public void addNewMember() {
		System.out.println("Enter member ID :");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name :");
		String name = sc.nextLine();
		System.out.println("Status of the member will be updated at the time of book issuance.");
		String status = null;
		System.out.println("Number of books Issued \"Borrowed\" \"Returned will be updated at the time fo book issue or return");
		int numberOfBooks = 0;
		System.out.println("Book IDs will be added at time of book issuance or Book return.");
		ArrayList<Integer> bookIds = new ArrayList<>();
		bookIds.add(0);
		Member member = new Member(id,name,status,numberOfBooks,bookIds);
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
		if(ch == 1) {
			System.out.println("EnterMember ID to search :");
			int id = sc.nextInt();
			for(Member i : members) {
				if(id == i.getMemberId()) {
					i.toString();
					break;
				}
				else {
					System.out.println("No member found on the entered ID");
				}
			}
		}
		else if(ch == 2) {
			System.out.println("Enter member Name to search :");
			String name = sc.nextLine();
			for(Member i : members) {
				if(name == i.getMemberName()) {
					System.out.println(i);
					break;
				}
			}
		}
	}


}
