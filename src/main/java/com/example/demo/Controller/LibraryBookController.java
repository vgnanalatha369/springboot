package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class LibraryBookController {

    // 1. GET - Display all books
    @GetMapping("/books")
    public String getAllBooks() {
        return "Displaying all books";
    }

    // 2. GET - Search book by ID
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book ID: " + id;
    }

    // 3. GET - Search book by author
    @GetMapping("/books/search")
    public String searchBookByAuthor(@RequestParam String author) {
        return "Books written by Author: " + author;
    }

    // 4. POST - Add a new book
    @PostMapping("/books")
    public String addBook(@RequestBody Book book) {
        return "Book added successfully: " + book;
    }

    // 5. PUT - Update book details
    @PutMapping("/books/{id}")
    public String updateBook(
            @PathVariable int id,
            @RequestBody Book book) {

        return "Book ID: " + id +
               " updated successfully: " + book;
    }

    // 6. DELETE - Delete a book
    @DeleteMapping("/books/{id}")
    public String deleteBook(@PathVariable int id) {
        return "Book ID: " + id + " deleted successfully";
    }
}

// Book class
class Book {

    private int bookId;
    private String title;
    private String author;
    private double price;

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book ID: " + bookId +
               ", Title: " + title +
               ", Author: " + author +
               ", Price: " + price;
    }
}

