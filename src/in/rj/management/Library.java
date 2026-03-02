package in.rj.management;

import java.util.ArrayList;

import in.rj.frame.Book;
import in.rj.members.Member;

public class Library {
	private ArrayList<Book> books;
	private ArrayList<Member> members;
	
	public Library() {
		books = new ArrayList<>();
		members = new ArrayList<>();
	}
	
	public void addBook(Book book) {
		books.add(book);
	}
	
	public void addMember(Member member) {
		members.add(member);
	}
	
	public Book findBookByIsbn(String isbn) {
		for(Book book : books) {
			if(book.getISBN().equals(isbn)) {
				return book;
			}
		}
		return null;
	}
	
	public Member findMemberById(String memId) {
		for(Member m : members) {
			if(m.getMemId().equals(memId)) {
				return m;
			}
		}
		return null;
	}
	
	public ArrayList<Book> searchBook(String keyword){
		ArrayList<Book> result = new ArrayList<>();
		keyword = keyword.toLowerCase();
		
		for(Book b : books) {
			if(b.getTitle().toLowerCase().contains(keyword) || 
					b.getAuthor().toLowerCase().contains(keyword)||
					b.getGenre().toLowerCase().contains(keyword)) {
				result.add(b);
			}
		}
		return result;
	}
	
	public void displayAllBooks() {
		System.out.println("\n=== ALL BOOKS ===");
        if(books.isEmpty()) {
            System.out.println("No books in library!");
            return;
        }
        
        for(Book book : books) {
        	book.displayInfo();
        	System.out.println("-".repeat(40));
        }
	}
	
	public void displayAvailableBooks() {
		System.out.println("\n=== AVAILABLE BOOKS ===");
		boolean found = false;
		
		for(Book book : books) {
			if(book.isAvlbl()) {
				book.displayInfo();
				System.out.println("-".repeat(40));
				found = true;
			}
		}
		
		if(!found) {
			System.out.println("⚠️ No books available at the moment!");
		}
	}
}
