#Library Management System

##Project Overview

The Library Management System is a console-based Java application that helps manage library operations such as adding books, registering members, borrowing books, returning books, and searching for books.

The system is designed using Object-Oriented Programming (OOP) concepts such as:

-> Encapsulation

-> Classes and Objects

-> Packages

-> ArrayList collections

-> Iterators

-> Modular architecture

This project simulates basic real-world library functionality in a simple and structured way.

##Features

-> Add new books to the library

-> Register new members

-> Display all books

-> Display available books

-> Search books by title, author, or genre

-> Borrow books with due date tracking

-> Return borrowed books

-> Console-based interactive menu system

##Project Structure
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
##Package Description

###in.rj.frame
-> The **Book class** which stores book details

###in.rj.members
-> The **Member class** to manage library members       

###in.rj.management 		 
-> Contains the **Library class** that manages books and members

###in.rj.main      		
-> Contains the **main program** to run the system

##Class Responsibilities
###Book

-> Represents a book in the library.

####Attributes:

-> ISBN

-> Title

-> Author

-> Genre

-> Availability status

-> Due date

####Functions:

-> Display book information

-> Track availability

-> Manage due dates

###Member

-> Represents a library member.

####Functions:

-> Borrow books

-> Return books

-> Track borrowed books list

###Library

-> Central management class.

####Functions:

-> Add books

-> Add members

-> Search books

-> Find books by ISBN

-> Find members by ID

-> Display books

###LibrarySystem (Main Class)

-> Provides a menu-driven interface for users.

-> Menu Options:

1. Add New Book
2. Register New Member
3. Display All Books
4. Display Available Books
5. Search Books
6. Borrow Book
7. Return Book
8. Exit

##Technologies Used

-> Java

-> OOP Concepts

-> Java Collections (ArrayList)

-> Java Time API (LocalDate)

-> Scanner for user input

##How to Run the Project
**1) Clone the repository**

-> git clone https://github.com/your-username/library-management-system.git

**2) Open the project**

Open the project in any Java IDE such as:

-> IntelliJ IDEA

-> Eclipse

-> VS Code

**3) Compile the project**

-> Compile all Java files.

Example:

-> javac LibrarySystem.java

**4) Run the program**

-> java LibrarySystem

###Example Workflow
=== LIBRARY MANAGEMENT SYSTEM ===
1. Add New Book
2. Register New Member
3. Display All Books
4. Display Available Books
5. Search Books
6. Borrow Book
7. Return Book
8. Exit

Example:

Enter Member ID: M101
Enter Book ISBN: B1001

Book borrowed successfully!
Due Date: 2026-03-10

##Future Improvements

-> Add database support (MySQL)

-> Add fine calculation for late returns

-> Add admin login system

-> Add GUI using Java Swing or JavaFX

-> Add book issue history tracking
