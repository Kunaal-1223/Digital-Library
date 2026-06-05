package com.ram.library.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.ram.library.entity.BookPage;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@RestController
@RequestMapping("/api/pages")
public class BookPageController {

    @PersistenceContext
    private EntityManager entityManager;

    @GetMapping("/{bookId}")
    public List<BookPage> getPages(@PathVariable Long bookId) {
        return entityManager.createQuery("SELECT bp FROM BookPage bp WHERE bp.bookId = :bookId", BookPage.class)
                .setParameter("bookId", bookId)
                .getResultList();
    }
}