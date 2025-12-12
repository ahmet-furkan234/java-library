package com.example.kutuphane.demo.controllers;

import com.example.kutuphane.demo.models.routes.BorrowBookRequest;
import com.example.kutuphane.demo.services.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book")
public class BorrowController {
    @Autowired
    private BorrowService service;

    @PostMapping("/borrow")
    public void borrowBook(@RequestBody BorrowBookRequest request){
        service.borrowBook(request);
    }
}
