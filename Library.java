
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added successfully!");
    }

    public void displayBooks() {
        if (books.isEmpty()) System.out.println("No books in library.");
        else {
            System.out.println("\nLibrary Books:");
            for (Book b : books) System.out.println(b);
        }
    }

    public void displayUsers() {
        if (users.isEmpty()) System.out.println("No users registered.");
        else {
            System.out.println("\nLibrary Users:");
            for (User u : users) System.out.println(u);
        }
    }

    public void issueBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null) System.out.println("Book not found.");
        else if (user == null) System.out.println("User not found.");
        else if (book.getAvailableCopies() <= 0) System.out.println("Book not available.");
        else {
            book.setAvailableCopies(book.getAvailableCopies() - 1);
            user.borrowBook();
            System.out.println("Book issued: " + book.getTitle() + " to " + user.getName());
        }
    }

    public void returnBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null) System.out.println("Book not found.");
        else if (user == null) System.out.println("User not found.");
        else {
            book.setAvailableCopies(book.getAvailableCopies() + 1);
            user.returnBook();
            System.out.println("Book returned: " + book.getTitle() + " by " + user.getName());
        }
    }

    private Book findBook(int id) {
        for (Book b : books) if (b.getId() == id) return b;
        return null;
    }

    private User findUser(int id) {
        for (User u : users) if (u.getId() == id) return u;
        return null;
    }
}
