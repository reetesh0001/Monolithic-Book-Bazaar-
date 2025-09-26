package com.bookbazaar.book_bazaar.repository;

import com.bookbazaar.book_bazaar.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByUser_Id(Long userId); // Correct method for finding books by user
}
