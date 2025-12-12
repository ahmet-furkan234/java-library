package com.example.kutuphane.demo.services;

import com.example.kutuphane.demo.models.Book;
import com.example.kutuphane.demo.models.routes.BookAddRequest;
import com.example.kutuphane.demo.models.routes.BookResponse;
import com.example.kutuphane.demo.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService{
    @Autowired
    private BookRepository repo;

    public void addBook (BookAddRequest book) {
        Book bookObj = new Book();
        bookObj.setTitle(book.getTitle());
        repo.save(bookObj);
    }

    public List<Book> findAllBooks() {

        return repo.findAll();
    }

    public Book getBookById (long id) {
        Optional<Book> optionalBook = repo.findById(id);
        if(optionalBook.get() == null){
            throw new RuntimeException("Agent not found.");
        }
        return optionalBook.get();
    }
}
