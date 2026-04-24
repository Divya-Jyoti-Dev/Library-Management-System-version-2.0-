import java.io.*;
import java.util.*;

public class Library {
    private HashMap<String, Book> books;

    public Library() {
        books = new HashMap<>();
    }

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
        System.out.println("Book added successfully!");
    }

    public void updateBook(String oldIsbn, String newTitle, String newAuthor, String newIsbn, int newCopies) {
        Book book = books.get(oldIsbn);
        if (book != null) {
            if (!oldIsbn.equals(newIsbn)) {
                books.remove(oldIsbn);
                book.setIsbn(newIsbn);
                books.put(newIsbn, book);
            }
            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            book.setTotalCopies(newCopies);
            System.out.println("Book updated successfully!");
        } else {
            System.out.println("Book not found.");
        }
    }

    public Book getBook(String isbn) {
        return books.get(isbn);
    }

    public void issueBook(String isbn) {
        Book book = books.get(isbn);
        if (book != null) {
            if (book.issueBook()) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("No copies available to issue.");
            }
        } else {
            System.out.println("Book not found.");
        }
    }

    public void returnBook(String isbn) {
        Book book = books.get(isbn);
        if (book != null) {
            book.returnBook();
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found)
            System.out.println("No books found with that title.");
    }

    public void searchByAuthor(String author) {
        boolean found = false;
        for (Book b : books.values()) {
            if (b.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found)
            System.out.println("No books found for that author.");
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("Library is empty.");
        } else {

            System.out.println("\n" + "=".repeat(95));
            System.out.printf("%-5s | %-25s | %-25s | %-15s | %-10s%n",
                    "S.No", "Title", "Author", "ISBN", "Available");
            System.out.println("-".repeat(95));

            int serialNo = 1;
            for (Book b : books.values()) {

                String copies = b.getAvailableCopies() + "/" + b.getTotalCopies();

                System.out.printf("%-5d | %-25.25s | %-25.25s | %-15s | %-10s%n",
                        serialNo++,
                        b.getTitle(),
                        b.getAuthor(),
                        b.getIsbn(),
                        copies);
            }
            System.out.println("=".repeat(95) + "\n");
        }
    }

    public Book findBookByFlex(String input) {
        for (Book b : books.values()) {
            if (b.getIsbn().equalsIgnoreCase(input) ||
                    b.getTitle().equalsIgnoreCase(input) ||
                    b.getAuthor().equalsIgnoreCase(input)) {
                return b;
            }
        }
        return null;
    }

    public void saveToFile(String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(books);
            System.out.println("Library saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving library: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            books = (HashMap<String, Book>) in.readObject();
            System.out.println("Library loaded successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("No saved library found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading library: " + e.getMessage());
        }
    }
}
