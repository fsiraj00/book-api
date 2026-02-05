package com.library.bookapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity //tells spring that this class represents a database table
@Table(name = "books") //This annotation allows us to set a table name although this is optional
public class Book {

    @Id //signifies that this is the primary key (uniquely identifies each record in a DB)
    @GeneratedValue(strategy = GenerationType.IDENTITY) //annotation to auto increment the ID
    private Long id;

    @NotBlank(message = "Must Enter A Title") //@NotBlank means that field can't be an empty string, white space or null
    private String title;

    @NotBlank(message = "Must Enter An Author")
    private String author;

    @NotBlank(message = "Must Enter An ISBN number")
    private String isbn;

    @NotNull(message = "Must Enter A Year") //@NotNull means field can't be null
    @Min(value = 1000, message = "Year must be at least 1000")
    @Max(value = 2100, message = "Year must be at most 2100")
    private int publishedYear;

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", publishedYear=" + publishedYear +
                '}';
    }

    //Need an empty constructor for JPA. It needs an empty constructor to create objects when it reads from the DB
    public Book() {}

    public Book(Long id, String title, String author, String isbn, int publishedYear) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }
}
