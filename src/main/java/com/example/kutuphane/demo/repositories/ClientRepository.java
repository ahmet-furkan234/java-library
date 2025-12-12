package com.example.kutuphane.demo.repositories;

import com.example.kutuphane.demo.models.Book;
import com.example.kutuphane.demo.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
