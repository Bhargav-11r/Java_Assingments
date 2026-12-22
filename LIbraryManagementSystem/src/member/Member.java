package member;
import java.util.ArrayList;

public class Member {
	
	private int memberId;
	private String memberName;
	//private String status;
	private int numberOfBooksIssued;
	private ArrayList<Integer> bookIDs = new ArrayList<Integer>();
	
	public Member(int memberId, String memberName/*, String status*/, int numberOfBooksIssued,ArrayList<Integer> bookIDs) {
		super();
		this.memberId = memberId;
		this.memberName = memberName;
	//	this.status = status;
		this.numberOfBooksIssued = numberOfBooksIssued;
		this.bookIDs =bookIDs;
	}
	
	public int getMemberId() {
		return memberId;
	}
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}
	public String getMemberName() {
		return memberName;
	}
	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
/*	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}*/
	public int getNumberOfBooksIssued() {
		return numberOfBooksIssued;
	}
	public void setNumberOfBooksIssued(int numberOfBooksIssued) {
		this.numberOfBooksIssued = numberOfBooksIssued;
	}
	public ArrayList<Integer> getBookIDs() {
		return bookIDs;
	}
	public void setBookIDs(ArrayList<Integer> bookIDs) {
		this.bookIDs = bookIDs;
	}

	@Override
	public String toString() {
		return "Member [memberId=" + memberId + ", memberName=" + memberName +/* ", status=" + status
				+ */", numberOfBooksIssued=" + numberOfBooksIssued + ", bookIDs=" + bookIDs + "]";
	}
	
	
	

}
