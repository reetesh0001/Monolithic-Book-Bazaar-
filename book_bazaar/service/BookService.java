package com.bookbazaar.book_bazaar.service;

import com.bookbazaar.book_bazaar.entity.Book;
import com.bookbazaar.book_bazaar.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    // Create book
    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    // Get books by user id
    public List<Book> getBooksByUserId(Long userId) {
        return bookRepository.findByUser_Id(userId);
    }

    // Get all books (ignores userId)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Delete book
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}
