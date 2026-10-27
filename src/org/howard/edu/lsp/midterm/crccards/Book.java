package org.howard.edu.lsp.midterm.crccards;

/**
 * Midterm - Question 1
 * Represents a book in the Library Lending System.
 * @author Evan Smiley @004002998
 */
public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private boolean available;

    /**
     *  Constructs new book. New books start as available
     * 
     * @param isbn is the book's ISBN
     * @param title is the book's name
     * @param author is the author of the book
     */
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    /**
     * Returns the book's ISBN
     * 
     * @return the ISBN
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Returns book title.
     * 
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns book's author
     * 
     * @return the author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Returns whether book is available or not
     * 
     * @return true if the book is available
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Marks the book as borrowed
     * 
     * @throws IllegalStateException if the book isn't available
     */
    public void borrowBook() {
        if (!available) {
            throw new IllegalStateException("Book is already borrowed: " + isbn);
        }
        available = false;
    }

    /**
     * Marks this book as available again.
     * 
     * @throws IllegalStateException if the book is already available
     */
    public void returnBook() {
        if (available) {
            throw new IllegalStateException("Book is already available: " + isbn);
        }
        available = true;
    }

    /**
     * Returns a string representation of this book
     */
    @Override
    public String toString() {
        return isbn + " " + title + " by " + author
                + (available ? " [AVAILABLE]" : " [BORROWED]");
    }
}
