package com.ram.library.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ram.library.entity.BookPage;

@Repository
public interface BookPageRepository extends JpaRepository<BookPage, Long> {

List<BookPage> findByBookId(Long bookId);

}