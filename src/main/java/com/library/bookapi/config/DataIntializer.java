package com.library.bookapi.config;

import com.library.bookapi.model.Book;
import com.library.bookapi.repository.BookRepository;

import org.springframework.boot.CommandLineRunner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


//This helps us add books (data) to the DB automatically when the app starts
@Configuration //this tells spring that this class configures stuff
public class DataIntializer {

    @Bean //this annotation tells spring to run this method when the application starts
    //CommandLineRunner is an interface that runs code after spring boot starts
    CommandLineRunner initDatabase(BookRepository repository){
        return args -> {
            //Add books when app starts (if db is empty)
            //passing null for id since spring will generate it automatically
            if (repository.count() == 0){
                repository.save(new Book(null, "The Hobbit", "J.R.R. Tolkien", "978-0547928227", 1937));
                repository.save(new Book(null, "1984", "George Orwell", "978-0451524935", 1949));
                repository.save(new Book(null, "To Kill a Mockingbird", "Harper Lee", "978-0061120084", 1960));
                repository.save(new Book(null, "Real Life", "Brandon Taylor", "978-0525538899", 2021));
                repository.save(new Book(null, "The Father Christmas Letters", "J.R.R. Tolkien", "978-0395249813", 1976));
            }
        };

    }
}
