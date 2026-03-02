package in.rj.members;

import java.util.ArrayList;
import java.util.Iterator;
import in.rj.frame.Book;

public class Member {
    private String memId;
    private String name;
    private String contact;
    private ArrayList<Book> borrowedBooks;

    public Member(String memId, String name, String contact) {
        this.memId = memId;
        this.name = name;
        this.contact = contact;
        borrowedBooks = new ArrayList<>();
    }

    public String getMemId() { return memId; }
    public String getName() { return name; }

    public boolean borrowBook(Book book) {
        if (!book.isAvlbl()) return false;

        borrowedBooks.add(book);
        book.setAvlbl(false);
        return true;
    }

    
    public boolean returnBook(String isbn) {
        Iterator<Book> iterator = borrowedBooks.iterator();

        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getISBN().equals(isbn)) {
                iterator.remove();
                book.setAvlbl(true);
                book.setDueDate(null);
                return true;
            }
        }
        return false;
    }
}