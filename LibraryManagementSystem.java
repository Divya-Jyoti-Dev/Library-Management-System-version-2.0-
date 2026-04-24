import java.io.*;
import java.util.*;

public class LibraryManagementSystem {
    static HashMap<String, User> userDb = new HashMap<>();
    static String userFile = "users.dat";

    static void saveUsers() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(userFile))) {
            out.writeObject(userDb);
        } catch (Exception e) {
        }
    }

    static void loadUsers() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(userFile))) {
            userDb = (HashMap<String, User>) in.readObject();
        } catch (Exception e) {
            userDb = new HashMap<>();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        String filename = "library.dat";

        loadUsers();
        library.loadFromFile(filename);

        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.println("\n--- Welcome to the System ---");
            System.out.println("1) Login");
            System.out.println("2) Register");
            System.out.println("3) Exit");
            System.out.print("Choice: ");
            int authChoice = sc.nextInt();
            sc.nextLine();

            if (authChoice == 1) {
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Password: ");
                String password = sc.nextLine();
                if (userDb.containsKey(email) && userDb.get(email).password.equals(password)) {
                    loggedIn = true;
                } else {
                    System.out.println("Invalid email or password.");
                }
            } else if (authChoice == 2) {
                System.out.print("Enter Email: ");
                String email = sc.nextLine();
                if (userDb.containsKey(email)) {
                    System.out.println("Error: This email is already registered!");
                } else {
                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();
                    userDb.put(email, new User(email, password));
                    saveUsers();
                    System.out.println("Registration successful! You can now login.");
                }
            } else if (authChoice == 3) {
                System.exit(0);
            }
        }

        boolean running = true;
        while (running) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1) Add Book");
            System.out.println("2) Issue Book");
            System.out.println("3) Return Book");
            System.out.println("4) Search by Title");
            System.out.println("5) Search by Author");
            System.out.println("6) Display All Books");
            System.out.println("7) Edit Book Data");
            System.out.println("8) Save and Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Enter Number of Copies: ");
                    int copies = sc.nextInt();
                    sc.nextLine();
                    Book book = new Book(title, author, isbn, copies);
                    library.addBook(book);
                    break;
                case 2:
                    System.out.print("Enter ISBN, Title, or Author to issue: ");
                    String searchInput = sc.nextLine();

                    Book bookToIssue = library.findBookByFlex(searchInput);

                    if (bookToIssue != null) {
                        System.out.println("\n--- Book Found ---");
                        System.out.println("Title : " + bookToIssue.getTitle());
                        System.out.println("Author: " + bookToIssue.getAuthor());
                        System.out.println("ISBN  : " + bookToIssue.getIsbn());
                        System.out.println("------------------");

                        library.issueBook(bookToIssue.getIsbn());
                    } else {
                        System.out.println("No book found matching: " + searchInput);
                    }
                    break;
                case 3:
                    System.out.print("Enter ISBN, Title, or Author to return: ");
                    String returnInput = sc.nextLine();

                    Book bookToReturn = library.findBookByFlex(returnInput);

                    if (bookToReturn != null) {
                        System.out.println("\n--- Book Found ---");
                        System.out.println("Title : " + bookToReturn.getTitle());
                        System.out.println("Author: " + bookToReturn.getAuthor());
                        System.out.println("ISBN  : " + bookToReturn.getIsbn());
                        System.out.println("------------------");

                        library.returnBook(bookToReturn.getIsbn());
                    } else {
                        System.out.println("No book found matching: " + returnInput);
                    }
                    break;
                case 4:
                    System.out.print("Enter title to search: ");
                    String searchTitle = sc.nextLine();
                    library.searchByTitle(searchTitle);
                    break;
                case 5:
                    System.out.print("Enter author to search: ");
                    String searchAuthor = sc.nextLine();
                    library.searchByAuthor(searchAuthor);
                    break;
                case 6:
                    library.displayAllBooks();
                    break;
                case 7:
                    System.out.print("Enter ISBN, Title, or Author of the book to edit: ");
                    String editInput = sc.nextLine();

                    Book existing = library.findBookByFlex(editInput);

                    if (existing != null) {
                        System.out.println("\n--- Current Details ---");
                        System.out.println("1. Title : " + existing.getTitle());
                        System.out.println("2. Author: " + existing.getAuthor());
                        System.out.println("3. ISBN  : " + existing.getIsbn());
                        System.out.println("4. Copies: " + existing.getTotalCopies());
                        System.out.println("-----------------------\n");

                        System.out.print("New Title [" + existing.getTitle() + "]: ");
                        String newTitle = sc.nextLine();
                        if (newTitle.trim().isEmpty())
                            newTitle = existing.getTitle();

                        System.out.print("New Author [" + existing.getAuthor() + "]: ");
                        String newAuthor = sc.nextLine();
                        if (newAuthor.trim().isEmpty())
                            newAuthor = existing.getAuthor();

                        System.out.print("New ISBN [" + existing.getIsbn() + "]: ");
                        String newIsbn = sc.nextLine();
                        if (newIsbn.trim().isEmpty())
                            newIsbn = existing.getIsbn();

                        System.out.print("New Total Copies [" + existing.getTotalCopies() + "]: ");
                        int newCopies = sc.nextInt();
                        sc.nextLine();

                        library.updateBook(existing.getIsbn(), newTitle, newAuthor, newIsbn, newCopies);
                    } else {
                        System.out.println("Book not found matching: " + editInput);
                    }
                    break;
                case 8:
                    library.saveToFile(filename);
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
        System.out.println("Goodbye!");
    }
}
