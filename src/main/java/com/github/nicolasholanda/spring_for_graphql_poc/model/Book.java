package com.github.nicolasholanda.spring_for_graphql_poc.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public record Book (String id, String name, int pageCount, String authorId) {

    private static final List<Book> books = new ArrayList<>();
    private static final AtomicInteger bookIdCounter = new AtomicInteger(3);

    static {
        books.add(new Book("book-1", "Effective Java", 416, "author-1"));
        books.add(new Book("book-2", "Hitchhiker's Guide to the Galaxy", 208, "author-2"));
        books.add(new Book("book-3", "Down Under", 436, "author-3"));
    }

    public static List<Book> getAllBooks() {
        return books;
    }

    public static Book createBook(String name, int pageCount, String authorId) {
        String id = "book-" + bookIdCounter.incrementAndGet();
        Book newBook = new Book(id, name, pageCount, authorId);
        books.add(newBook);
        return newBook;
    }

    public static boolean deleteBook(String id) {
        return books.removeIf(book -> book.id.equals(id));
    }
}