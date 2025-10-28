package com.github.nicolasholanda.spring_for_graphql_poc.controller;

import com.github.nicolasholanda.spring_for_graphql_poc.model.Author;
import com.github.nicolasholanda.spring_for_graphql_poc.model.Book;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class BookController {

    @QueryMapping
    public List<Book> books() {
        return Book.getAllBooks();
    }

    @SchemaMapping
    public Author author(Book book) {
        return Author.getById(book.authorId());
    }

    @MutationMapping
    public Book createBook(@Argument String name, @Argument int pageCount, @Argument String authorId) {
        return Book.createBook(name, pageCount, authorId);
    }

    @MutationMapping
    public boolean deleteBook(@Argument String id) {
        return Book.deleteBook(id);
    }
}