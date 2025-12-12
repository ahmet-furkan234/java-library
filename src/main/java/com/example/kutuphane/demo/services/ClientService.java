package com.example.kutuphane.demo.services;

import com.example.kutuphane.demo.models.Client;
import com.example.kutuphane.demo.repositories.BorrowRepository;
import com.example.kutuphane.demo.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClientService  {
    @Autowired
    private ClientRepository repo;

    public void registerClient (Client client) {
        repo.save(client);
    }

}
