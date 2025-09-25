
public class User {
	 private int id;
	 private String name;
	 private int borrowedBooks; // number of books currently borrowed

	 public User(int id, String name) {
		 this.id = id;
	     this.name = name;
	     this.borrowedBooks = 0;
	     }

	    // Getters and Setters
	 public int getId() {
		 return id;
	 }
	 public String getName() { 
		 return name; 
	 }
	 public int getBorrowedBooks() {
		 return borrowedBooks;
	 }
	 public void borrowBook() {
		 borrowedBooks++; 
	 }
	 public void returnBook() {
		 borrowedBooks--;
	 }

	 @Override
	 public String toString() {
		 return id + " | " + name + " | Borrowed Books: " + borrowedBooks;
	 }
}
