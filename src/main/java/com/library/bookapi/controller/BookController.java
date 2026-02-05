package com.library.bookapi.controller;


import com.library.bookapi.model.Book; //importing model class

import com.library.bookapi.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

//handles HTTP requests, what we return is sent as a HTTP response body. Controller calls the repository to make changes to the database

//When using @RestController, what we return is sent as a HTTP response body
@RestController
@RequestMapping("/api/books") //this applies to all methods
public class BookController {

    //this controller uses the database now instead of the hardcoded list
    //don't have to hard code creating objects, spring does it for us
    private final BookRepository bookRepository; //injecting the repository

    public BookController(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }


    /*
    * The return type here is Page<Book> instead of List since we want to return pagination info
    * Such as - page number, total pages, total elements, if its sorted or not etc
    * */
    @GetMapping
    public Page<Book> getAllBooks(
            @RequestParam(required = false) String sort,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        Pageable pageable;

        /*
            lets say PageRequest.of(0,4); this means we want the first page (page 0) and
            size means that it will show 4 items per page.

            Examples:
            PageRequest.of(1,2) - show me the second page and display two items at a time.
            PageRequest.of(4,5) - show me the fifth page and display 5 items per page.
            size - elements we want per page
            page - which page number you want (starting from 0 which is the first page)
            total number of pages is automatically calculated so totalPages = totalElements/size
         */

        //if sort is provided, create pageable with sorting
        if(sort != null && !sort.isEmpty()){
            pageable = PageRequest.of(page, size, Sort.by(sort));
        } else {
            //no sorting
            pageable = PageRequest.of(page, size);
        }


        return bookRepository.findAll(pageable);

    }

    /*
    @GetMapping
    public List<Book> getAllBooks(@RequestParam(required = false) String sort){
        //checking if user entered anything to sort by. If not, we return all how it was added to the database
        //we first check for null since if that's true, it immediately returns all books. If null is false
        //(meaning sort is NOT null), then we check isEmpty(). If we checked isEmpty() first when sort is null, it would crash the program
        if(sort == null || sort.isEmpty() ) {
            return bookRepository.findAll();
        }

        Sort sortBy = Sort.by(sort); //depending on if the user provides a sort paramater for example /api/books?sort=title, then we create a sort object and return the sorted results.

        return bookRepository.findAll(sortBy);
    }*/

    //here we are reading what we are entering dynamically in the URL
    @GetMapping("/{id}")
    public Book getSingleBook(@PathVariable Long id){ //we take that dynamic value from the url and set
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Book not found with id: " + id
                ));
    }

    @GetMapping("/search/author")
    public List<Book> searchByAuthor(@RequestParam String author){
        List<Book> listOfBooksByAuthor = bookRepository.findByAuthorContainingIgnoreCase(author);
        if (listOfBooksByAuthor.isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No books from author : " + author
            );

        }
        return listOfBooksByAuthor;
    }

    @GetMapping("/search/byYear")
    public List<Book> getBookByYearRange(@RequestParam Integer startYear, @RequestParam Integer endYear){
        List<Book> booksWithinGivenRange = bookRepository.findByPublishedYearBetween(startYear,endYear);
        if(booksWithinGivenRange.isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No books found within range: " + startYear + " to " + endYear
            );
        }
        return booksWithinGivenRange;
    }


    //Save method does two things. If id is null, then it creates something new. If we pass in an id then it will try to update the existing. So if id null it uses INSERT, if id exists then it uses UPDATE (sql commands)
    @PostMapping
    //@RequestBody converts JSON into Book object using the setters from Book entity class
    public Book addBook(@Valid @RequestBody Book newBook){
        return bookRepository.save(newBook); //save method instructs Spring Data JPA to insert new book into books
    }

    @PutMapping("/{id}")
    public Book updateBook(@Valid @RequestBody Book updatedBook,@PathVariable Long id){
        //checking if id exists, if not then return error
        if(!bookRepository.existsById(id)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Book not found with id: " + id
            );
        }
        //set the id to the one from the path variable for new book
        updatedBook.setId(id);

        //Update the new book
        return  bookRepository.save(updatedBook);
    }

    @DeleteMapping("/{id}")
    public Book removeBook(@PathVariable Long id){
        //trying to find a book with this ID in the DB
        //if found - store it in the booksToBeRemoved variable and if not throw 404 error
        Book bookToBeRemoved = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Book not found with id: " + id
                ));
        //since there is a book with that id, lets delete that book with that id from the DDB
        bookRepository.deleteById(id);

        //earlier we stored the book we will be deleting under bookToBeRemoved since we want the caller to know what was deleted
        return bookToBeRemoved;
    }



}
