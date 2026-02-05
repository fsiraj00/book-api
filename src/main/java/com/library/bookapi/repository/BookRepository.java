package com.library.bookapi.repository;

import com.library.bookapi.model.Book;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

//This is the repository layer and it is responsible for communicating with the DB.

//talks to the database, gets/saves/updates database

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
//JpaRepository<Book, Long> - this signifies that this repository interface works with Book objects and the ID type is Long

//this allows Spring to do the sql methods.

//    Spring Data JPA automatically gives you methods like:
//    findAll() - get all books   - SELECT * from books (books is the name of the table we set)
//    findById(id) - get one book - SELECT * from books WHERE id = ?
//    save(book) - add or update a book - INSERT/UPDATE
//    deleteById(id) - delete a book - DELETE FROM books WHERE id = ?
    //Spring can implement this method automatically by reading the name and generating SQL
    //the below would be SELECT * FROM books WHERE LOWER(author) LIKE LOWER('%nameOfAuthor%')
    //find by is SELECT. Author is the field to search. Containing is LIKE'%value%' and ignore case is case-insensitive
    List<Book> findByAuthorContainingIgnoreCase(String author);

    List<Book> findByPublishedYearBetween(Integer startTear, Integer endYear);
}
