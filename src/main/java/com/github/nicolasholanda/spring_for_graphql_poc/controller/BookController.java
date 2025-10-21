package com.github.nicolasholanda.spring_for_graphql_poc.controller;

import com.github.nicolasholanda.spring_for_graphql_poc.model.Author;
import com.github.nicolasholanda.spring_for_graphql_poc.model.Book;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
public class BookController {

    @QueryMapping
    public Book bookById(@Argument String id) {
        return Book.getById(id);
    }

    @SchemaMapping
    public Author author(Book book) {
        return Author.getById(book.authorId());
    }
}