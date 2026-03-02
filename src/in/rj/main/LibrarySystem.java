package in.rj.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import in.rj.frame.Book;
import in.rj.members.Member;
import in.rj.management.Library;

public class LibrarySystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        boolean run = true;

        while (run) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Book");
            System.out.println("2. Register New Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Display Available Books");
            System.out.println("5. Search Books");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");

            System.out.print("-> Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {

                case 1: {
                    System.out.println("\n=== ADD NEW BOOK ===");

                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();

                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter Genre: ");
                    String genre = scanner.nextLine();

                    Book book = new Book(isbn, title, author, genre);
                    library.addBook(book);
                    
                    System.out.println("✅ Book added sucessfully!");
                    break;
                }

                case 2: {
                    System.out.println("\n=== REGISTER NEW MEMBER ===");

                    System.out.print("Enter Member ID: ");
                    String memId = scanner.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Contact Number: ");
                    String contact = scanner.nextLine();

                    Member member = new Member(memId, name, contact);
                    library.addMember(member);
                    
                    System.out.println("✅ Member registered sucessfully!");
                    break;
                }

                case 3: {
                    library.displayAllBooks();
                    break;
                }

                case 4: {
                    library.displayAvailableBooks();
                    break;
                }

                case 5: {
                    System.out.println("\n=== SEARCH BOOKS ===");
                    System.out.print("Enter search keyword: ");
                    String keyword = scanner.nextLine();

                    ArrayList<Book> result = library.searchBook(keyword);

                    if (result.isEmpty()) {
                        System.out.println("No books found!");
                    } else {
                        for (Book book : result) {
                            System.out.println("ISBN: " + book.getISBN());
                            System.out.println("Title: " + book.getTitle());
                            System.out.println("Author: " + book.getAuthor());
                            System.out.println("Genre: " + book.getGenre());
                            System.out.println("Status: " +
                                    (book.isAvlbl() ? "Available" : "Not Available"));
                            System.out.println("--------------------");
                        }
                    }
                    break;
                }

                case 6: {
                	System.out.println("\n=== BORROW BOOK ===");

                    System.out.print("Enter Member ID: ");
                    String memId = scanner.nextLine();

                    System.out.print("Enter Book ISBN: ");
                    String isbn = scanner.nextLine();

                    Member member = library.findMemberById(memId);
                    Book book = library.findBookByIsbn(isbn);

                    if (member == null) {
                        System.out.println("❌ Member not found!");
                        break;
                    }

                    if (book == null) {
                        System.out.println("❌ Book not found!");
                        break;
                    }

                    if (!member.borrowBook(book)) {
                        System.out.println("⛔ Book already borrowed!");
                        break;
                    }

                    LocalDate dueDate = LocalDate.now().plusDays(10);
                    book.setDueDate(dueDate);

                    System.out.println("Book borrowed successfully!");
                    System.out.println("Member: " + member.getName());
                    System.out.println("Book: " + book.getTitle());
                    System.out.println("Due Date: " + dueDate);
                    System.out.println("✅ Book borrowed sucessfully!");
                    break;
                    
                }
                case 7: {
                	System.out.println("\n=== RETURN BOOK ===");

                    System.out.print("Enter Member ID: ");
                    String memId = scanner.nextLine();

                    System.out.print("Enter Book ISBN: ");
                    String isbn = scanner.nextLine();

                    Member member = library.findMemberById(memId);

                    if (member == null) {
                        System.out.println("Member not found!");
                        break;
                    }

                    if (!member.returnBook(isbn)) {
                        System.out.println("❌ This member did not borrow this book!");
                        break;
                    }

                    System.out.println("Book returned successfully!");
                    System.out.println("Member: " + member.getName());
                    System.out.println("✅ Book returned sucessfully!");
                    break;
                    
                }

                case 8: {
                    System.out.println("Thanks for using Library Management System!");
                    run = false;
                    break;
                }

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
        scanner.close();
    }
}