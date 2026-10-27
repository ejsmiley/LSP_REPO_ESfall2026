package org.howard.edu.lsp.midterm.crccards;

/**
 * Midterm - Question 1
 * Represents a library that maintains a collection of books.
 * @author Evan Smiley @004002998
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {

    private static final int BORROW_LIMIT = 3;

    private final Map<String, Book> books = new HashMap<>();

    /**
     * Adds a book to this library's collection.
     *
     * @param book the book to add
     * @throws IllegalArgumentException if a book with the same ISBN already exists
     */
    public void addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException(
                    "Duplicate ISBN: " + book.getIsbn());
        }
        books.put(book.getIsbn(), book);
    }

    /**
     * Returns the book with the given ISBN, or null if absent.
     *
     * @param isbn the ISBN to search for
     * @return the matching Book or null
     */
    public Book findBook(String isbn) {
        return books.get(isbn);
    }

    /**
     * Borrows the book with the given ISBN from this library.
     *
     * @param isbn the ISBN of the book to borrow
     * @throws IllegalArgumentException if the ISBN is not in this library
     * @throws IllegalStateException    if the book is already borrowed or the
     *                                  three-book borrowing limit would be exceeded
     */
    public void borrowBook(String isbn) {
        Book book = books.get(isbn);
        if (book == null) {
            throw new IllegalArgumentException("ISBN not in library: " + isbn);
        }
        if (!book.isAvailable()) {
            throw new IllegalStateException("Book already borrowed: " + isbn);
        }
        if (getBorrowedBookCount() >= BORROW_LIMIT) {
            throw new IllegalStateException(
                    "Borrowing limit of " + BORROW_LIMIT + " reached");
        }
        book.borrowBook();
    }

    /**
     * Returns the book with the given ISBN to this library.
     *
     * @param isbn the ISBN of the book to return
     * @throws IllegalArgumentException if the ISBN is not in this library
     * @throws IllegalStateException    if the book is already available
     */
    public void returnBook(String isbn) {
        Book book = books.get(isbn);
        if (book == null) {
            throw new IllegalArgumentException("ISBN not in library: " + isbn);
        }
        book.returnBook();
    }

    /**
     * Returns all currently available books.
     *
     * @return a list of available books (empty if none)
     */
    public List<Book> getAvailableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                result.add(book);
            }
        }
        return result;
    }

    /**
     * Returns all books by the given author (case-sensitive exact match),
     * including borrowed books.
     *
     * @param author the exact author name
     * @return a list of matching books (empty if none)
     */
    public List<Book> getBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getAuthor().equals(author)) {
                result.add(book);
            }
        }
        return result;
    }

    /**
     * Returns all books in this library sorted by ISBN ascending.
     * Does not modify library contents or book states.
     *
     * @return a new sorted list of all books (empty if library is empty)
     */
    public List<Book> getBooksSortedByIsbn() {
        List<Book> result = new ArrayList<>(books.values());
        Collections.sort(result, (a, b) -> a.getIsbn().compareTo(b.getIsbn()));
        return result;
    }

    /**
     * Returns the current number of borrowed books in this library.
     *
     * @return the borrowed book count
     */
    public int getBorrowedBookCount() {
        int count = 0;
        for (Book book : books.values()) {
            if (!book.isAvailable()) {
                count++;
            }
        }
        return count;
    }
}

