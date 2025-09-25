import java.util.Scanner;

public class LibraryBook {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Add User");
            System.out.println("3. Display Books");
            System.out.println("4. Display Users");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Title: "); String title = sc.nextLine();
                    System.out.print("Enter Author: "); String author = sc.nextLine();
                    System.out.print("Enter Price: "); int price = sc.nextInt();
                    System.out.print("Enter Available Copies: "); int copies = sc.nextInt();
                    library.addBook(new Book(id, title, author, price, copies));
                }
                case 2 -> {
                    System.out.print("Enter User ID: "); int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: "); String name = sc.nextLine();
                    library.addUser(new User(id, name));
                }
                case 3 -> library.displayBooks();
                case 4 -> library.displayUsers();
                case 5 -> {
                    System.out.print("Enter Book ID to issue: "); int bookId = sc.nextInt();
                    System.out.print("Enter User ID: "); int userId = sc.nextInt();
                    library.issueBook(bookId, userId);
                }
                case 6 -> {
                    System.out.print("Enter Book ID to return: "); int bookId = sc.nextInt();
                    System.out.print("Enter User ID: "); int userId = sc.nextInt();
                    library.returnBook(bookId, userId);
                }
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}
