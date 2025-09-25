
public class Book {
	 private int id;
	 private String title;
	 private String author;
	 private int price;
	 private int availableCopies;

	 public Book(int id, String title, String author, int price, int availableCopies) {
		 this.id = id;
		 this.title = title;
		 this.author = author;
		 this.price = price;
		 this.availableCopies = availableCopies;
	  }

	    // Getters and Setters
	  public int getId() { 
		  return id; 
		  }
	  public String getTitle() { 
		  return title; 
		  }
	  public String getAuthor() { 
		  return author; 
		  }
	  public int getPrice() {
		  return price; 
		  }
	  public int getAvailableCopies() {
		  return availableCopies;
		  }
	  public void setAvailableCopies(int availableCopies) {
		  this.availableCopies = availableCopies;
		  }

	  @Override
	  public String toString() {
		  return id + " | " + title + " | " + author + " | Rs. " + price + " | Available: " + availableCopies;
	  }	
}
