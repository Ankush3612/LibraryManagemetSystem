package in.ap;

import java.util.*;

//Book Class
class Book {
 private int id;
 private String title;
 private String author;
 private boolean isIssued;

 public Book(int id, String title, String author) {
     this.id = id;
     this.title = title;
     this.author = author;
     this.isIssued = false;
 }

 public int getId() { return id; }
 public String getTitle() { return title; }
 public String getAuthor() { return author; }
 public boolean isIssued() { return isIssued; }

 public void issueBook() { isIssued = true; }
 public void returnBook() { isIssued = false; }

 @Override
 public String toString() {
     return id + " - " + title + " by " + author + (isIssued ? " (Issued)" : " (Available)");
 }
}

//User Class
class User {
 private int userId;
 private String name;

 public User(int userId, String name) {
     this.userId = userId;
     this.name = name;
 }

 public int getUserId() { return userId; }
 public String getName() { return name; }

 @Override
 public String toString() {
     return userId + " - " + name;
 }
}

//Library Class
class Library {
 private List<Book> books = new ArrayList<>();
 private Map<Integer, Integer> issuedBooks = new HashMap<>(); 
 // Map<BookId, UserId>

 // Add book to library
 public void addBook(Book book) {
     books.add(book);
 }

 // Display all books
 public void displayBooks() {
     for (Book book : books) {
         System.out.println(book);
     }
 }

 // Issue a book
 public void issueBook(int bookId, User user) {
     for (Book book : books) {
         if (book.getId() == bookId) {
             if (!book.isIssued()) {
                 book.issueBook();
                 issuedBooks.put(bookId, user.getUserId());
                 System.out.println(user.getName() + " issued: " + book.getTitle());
             } else {
                 System.out.println("Book already issued!");
             }
             return;
         }
     }
     System.out.println("Book not found!");
 }

 // Return a book
 public void returnBook(int bookId, User user) {
     if (issuedBooks.containsKey(bookId) && issuedBooks.get(bookId) == user.getUserId()) {
         for (Book book : books) {
             if (book.getId() == bookId) {
                 book.returnBook();
                 issuedBooks.remove(bookId);
                 System.out.println(user.getName() + " returned: " + book.getTitle());
                 return;
             }
         }
     } else {
         System.out.println("This book was not issued to " + user.getName());
     }
 }
}
public class LibrarySystem 

{
	  public static void main(String[] args) {
	        Library library = new Library();

	        // Add books
	        library.addBook(new Book(1, "Java Basics", "James Gosling"));
	        library.addBook(new Book(2, "Python Crash Course", "Eric Matthes"));
	        library.addBook(new Book(3, "C++ Primer", "Stanley Lippman"));

	        // Create users
	        User user1 = new User(101, "Ankush");
	        User user2 = new User(102, "Rahul");

	        // Show available books
	        System.out.println("\nAvailable Books:");
	        library.displayBooks();

	        // Issue books
	        System.out.println("\nIssuing Books:");
	        library.issueBook(1, user1);
	        library.issueBook(2, user2);
	        library.issueBook(1, user2); // Already issued

	        // Show books after issue
	        System.out.println("\nBooks After Issue:");
	        library.displayBooks();

	        // Return books
	        System.out.println("\nReturning Books:");
	        library.returnBook(1, user1);
	        library.returnBook(2, user1); // Wrong user

	        // Final books status
	        System.out.println("\nFinal Books Status:");
	        library.displayBooks();
	    }

}
