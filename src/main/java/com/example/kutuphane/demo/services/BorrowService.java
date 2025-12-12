package com.example.kutuphane.demo.services;

import com.example.kutuphane.demo.models.Borrow;
import com.example.kutuphane.demo.models.routes.BorrowBookRequest;
import com.example.kutuphane.demo.repositories.BorrowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class BorrowService {
    @Autowired
    private BorrowRepository repo;

    public void borrowBook (BorrowBookRequest borrow) {
        Borrow borrowObj = new Borrow();
        borrowObj.setBorrowDate(new Date());
        borrowObj.setBookId(borrow.getBookId());
        borrowObj.setClientId(borrow.getClientId());
        repo.save(borrowObj);
    }
}
