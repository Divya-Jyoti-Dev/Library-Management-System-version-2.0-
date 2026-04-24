import java.io.*;

public class Book implements Serializable {
    private String title;
    private String author;
    private String isbn;
    private int totalCopies;
    private int availableCopies;

    public Book(String title, String author, String isbn, int copies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = copies;
        this.availableCopies = copies;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTotalCopies(int newTotal) {
        int diff = newTotal - this.totalCopies;
        this.totalCopies = newTotal;
        this.availableCopies += diff;
        if (this.availableCopies < 0)
            this.availableCopies = 0;
    }

    public boolean issueBook() {
        if (availableCopies > 0) {
            availableCopies--;
            return true;
        }
        return false;
    }

    public void returnBook() {
        if (availableCopies < totalCopies)
            availableCopies++;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author +
                ", ISBN: " + isbn + ", Available: " + availableCopies + "/" + totalCopies;
    }
}