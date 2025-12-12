package com.example.kutuphane.demo.controllers;


import com.example.kutuphane.demo.models.Book;
import com.example.kutuphane.demo.models.routes.BookAddRequest;
import com.example.kutuphane.demo.models.routes.BookResponse;
import com.example.kutuphane.demo.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping("/add")
    public void addBook(@RequestBody BookAddRequest request){
        service.addBook(request);
    }

    @GetMapping("/")
    public List<Book> getBooks(){
        return service.findAllBooks();
    }

    @GetMapping()
    public Book getBooksById(@RequestParam int id){
        return service.getBookById(id);
    }
}
