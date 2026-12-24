
package member;

import java.util.ArrayList;

public class Member {

    private int memberId;
    private String memberName;
    private int numberOfBooksIssued;
    private ArrayList<Integer> bookIDs;

    public Member(int memberId, String memberName,
                  int numberOfBooksIssued) {

        this.memberId = memberId;
        this.memberName = memberName;
        this.numberOfBooksIssued = numberOfBooksIssued;
        this.bookIDs = new ArrayList<Integer>();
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
        return "Member [memberId=" + memberId
                + ", memberName=" + memberName
                + ", numberOfBooksIssued=" + numberOfBooksIssued
                + ", bookIDs=" + bookIDs + "]";
    }
}
