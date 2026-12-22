package librarymanagementsystem;
import book.BookServices;
import book.BookIssue;
import book.BookReturn;
import member.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  BookServices bs = new BookServices();

	      MemberServices ms = new MemberServices();

	     BookReturn br;
	     BookIssue bi; 
	      br = new BookReturn(bs.getBooks(),ms.getMembers(),bi.getHistory());
	       bi = new BookIssue(bs.getBooks(),ms.getMembers(),ms.getIdOfBooks(),br.getTransactionHistory());
	      

	}

}
