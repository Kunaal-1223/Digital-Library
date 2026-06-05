package com.ram.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ram.library.entity.Book;
import com.ram.library.responsemodel.ShelfCurrentLoansResponse;
import com.ram.library.service.BookService;

@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    // Demo user
    private final String DEMO_USER = "demo@test.com";

    @GetMapping("/secure/currentLoans")
    public List<ShelfCurrentLoansResponse> currentLoans() throws Exception {
        return bookService.currentLoans(DEMO_USER);
    }

    @GetMapping("/secure/currentLoans/count")
    public int currentLoanCount() {
        return bookService.currentLoanCount(DEMO_USER);
    }

    @GetMapping("/secure/checkout")
    public Boolean checkoutBookByUser(@RequestParam Long bookId) {
        return bookService.checkoutBookByUser(DEMO_USER, bookId);
    }

    @PutMapping("/secure/checkout")
    public Book checkout(@RequestParam Long bookId) throws Exception {
        return bookService.checkoutBook(DEMO_USER, bookId);
    }

    @PutMapping("/secure/return")
    public void returnBook(@RequestParam Long bookId) throws Exception {
        bookService.returnBook(DEMO_USER, bookId);
    }

    @PutMapping("/secure/renewLoan")
    public void renewLoan(@RequestParam Long bookId) throws Exception {
        bookService.renewLoan(DEMO_USER, bookId);
    }
}