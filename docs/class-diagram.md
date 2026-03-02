```
+-------------------+
|       Book        |
+-------------------+
| - isbn : String   |
| - title : String  |
| - author : String |
| - genre : String  |
| - isAvlbl : bool  |
| - dueDate : Date  |
+-------------------+
| + displayInfo()   |
| + getISBN()       |
| + setDueDate()    |
+-------------------+

          ▲
          |
          |
+-------------------------+
|        Member           |
+-------------------------+
| - memId : String        |
| - name : String         |
| - contact : String      |
| - borrowedBooks : List  |
+-------------------------+
| + borrowBook(Book)      |
| + returnBook(String)    |
+-------------------------+

          ▲
          |
          |
+---------------------------+
|         Library           |
+---------------------------+
| - books : List<Book>      |
| - members : List<Member>  |
+---------------------------+
| + addBook()               |
| + addMember()             |
| + searchBook()            |
| + findBookByIsbn()        |
| + findMemberById()        |
| + displayAllBooks()       |
+---------------------------+

          ▲
          |
+---------------------------+
|      LibrarySystem        |
+---------------------------+
| + main()                  |
+---------------------------+```