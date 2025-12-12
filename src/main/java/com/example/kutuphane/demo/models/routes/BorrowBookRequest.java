package com.example.kutuphane.demo.models.routes;

import java.util.Date;

public class BorrowBookRequest {
    private long bookId;
    private long clientId;

    public long getBookId() {
        return bookId;
    }

    public void setBookId(long bookId) {
        this.bookId = bookId;
    }

    public long getClientId() {
        return clientId;
    }

    public void setClientId(long clientId) {
        this.clientId = clientId;
    }
}
