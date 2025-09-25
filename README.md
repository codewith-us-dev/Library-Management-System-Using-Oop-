**Library Management System (Java OOP)**


Project Overview

The Library Management System is a console-based Java application developed using Object-Oriented Programming (OOP) principles. The main goal of the project is to simulate the basic operations of a library, including managing books, registering users, issuing and returning books, and tracking book availability. This project is designed as a learning exercise to understand how to structure a program using multiple classes and OOP concepts.

Purpose of the Project

  The project aims to:
  
    1. Demonstrate practical use of classes and objects in Java.
    
    2. Apply encapsulation by keeping class properties private and providing getters/setters.
    
    3. Show modular programming by separating responsibilities into Book, User, and Library classes.
    
    4. Provide a simple menu-driven interface for users to interact with the library.
    

Key Functionalities

  Manage Books
  
    1. Add new books to the library.
    
    2. Track the available copies of each book.
    
    3. Display all books with details like ID, title, author, price, and availability.
    

  Manage Users
  
    1. Register new users in the library system.
    
    2. Track the number of books each user has borrowed.
    
    3. Display all registered users with their details.
    

  Issue and Return Books
  
    1. Issue books to users if copies are available.
    
    2.Automatically update the available copies of the book and the borrowed count of the user.
    
    3. Return books and update the library records accordingly.

Classes in the Project

  1. Book.java – Represents a book with attributes such as ID, title, author, price, and available copies.
   
  2. User.java – Represents a library user with attributes such as ID, name, and borrowed books count.
  
  3. Library.java – Manages the collection of books and users and handles the issue/return logic.
  
  4. LibraryBook.java – The main class that provides a menu-driven interface for the user to interact with the library system.


How the Project Works:

  1. The user interacts with the program via a text-based menu.
    
  2. Users can add books, register users, display books/users, issue and return books by selecting the appropriate menu options.
  
  3. The program checks for book availability before issuing and automatically updates the records.
  
  4. This design allows multiple books and users to be managed efficiently in a single system.


Technologies Used

    Java – Programming language

    Eclipse IDE / Terminal – Development and execution environment
    
    OOP Concepts – Classes, objects, encapsulation, modular design

References
  
  1. YouTube tutorials for Java OOP concepts
  
  2. GeeksforGeeks for syntax and examples
  
  3. ChatGPT for code review and guidance

     
Author

Name: Priyanka M
Github : https://github.com/settings/profile
