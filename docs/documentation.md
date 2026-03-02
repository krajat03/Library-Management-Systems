#Library Management System Documentation
##1. Introduction

-> The Library Management System is a console-based Java application designed to manage basic library operations such as managing books, registering members, borrowing books, returning books, and searching for books.

-> The system follows Object-Oriented Programming (OOP) principles and uses Java collections to manage data efficiently.

##2. System Architecture

-> The project is structured using multiple packages for modularity and maintainability.

```LibraryManagementSystem/
├── JRE System Library 
├── src/
│   ├── in.rj.frame/
│   │   └── Book.java
│   ├── in.rj.main/
│   │   └── LibrarySystem.java
│   ├── in.rj.management/
│   │   └── Library.java
│   └── in.rj.members/
│       └── Member.java
├── .settings/
├── docs/
│   ├── class-diagram.md
│   └── documentation.md
├── sample_data/
│   ├── sample_books.md
│   └── sample_members.md
├── .classpath
├── .project
└── README.md
```


##Package Responsibilities
###in.rj.frame

-> Contains the Book class which represents library books

###in.rj.members

-> Contains the Member class for library members

###in.rj.management
-> Contains the Library class that manages books and members

###in.rj.main
-> Contains the main driver class

##3. Core Classes
###3.1 Book Class

####Package: in.rj.frame

-> Represents a book stored in the library.

####Attributes

-> isbn: Unique identifier for the book

-> title: Title of the book

-> author: Author name

-> genre: Book category

-> isAvlbl:	Availability status

-> dueDate:	Date when the book must be returned

####Methods

#####Method	Description
-> displayInfo(): Displays book details

-> getISBN(): Returns ISBN

-> getTitle(): Returns title

-> getAuthor():	Returns author

-> getGenre(): Returns genre

-> isAvlbl(): Checks availability

-> setDueDate(): Sets return due date


###3.2 Member Class

####Package: **in.rj.members**

-> Represents a library member who can borrow and return books.

####Attributes
-> memId: String Member ID

-> name: String	Member name

-> contact:	String Contact information

-> borrowedBooks: ArrayList<Book> List of borrowed books

####Methods
#####Method	Description
-> borrowBook(Book book): Borrow a book

-> returnBook(String isbn):	Return a book

-> getMemId(): Returns member ID

-> getName(): Returns member name

###3.3 Library Class

####Package: **in.rj.management**

-> Manages all books and members.

#####Attributes

-> books: ArrayList<Book> List of books

-> members:	ArrayList<Member> List of members

#####Methods

-> addBook(Book book): Adds a new book

-> addMember(Member member): Registers a member

-> findBookByIsbn(String isbn):	Finds book by ISBN

-> findMemberById(String id): Finds member by ID

-> searchBook(String keyword): Searches books

-> displayAllBooks(): Displays all books

-> displayAvailableBooks(): Displays available books

###3.4 LibrarySystem Class

####Package: **in.rj.main**

-> Acts as the main driver class and provides a menu-driven interface.

#####Functionalities

-> Add Book

-> Register Member

-> Search Books

-> Display Books

-> Borrow Book

-> Return Book

-> Exit System

##4. System Workflow
-> Book Borrowing Process

-> User enters Member ID

-> System verifies the member exists

-> User enters Book ISBN

-> System checks book availability

-> Book is added to the member's borrowed list

-> Due date is assigned (10 days)

-> Book Returning Process

-> User enters Member ID

-> System verifies member

-> User enters Book ISBN

-> System removes the book from borrowed list

-> Book becomes available again

##5. Technologies Used

-> Java

-> Object-Oriented Programming

-> Java Collections (ArrayList)

-> Java Time API (LocalDate)

-> Scanner for input handling

##6. Future Enhancements

-> Database integration (MySQL)

-> GUI interface (JavaFX / Swing)

-> Late return fine system

-> Book reservation feature

-> Admin authentication system