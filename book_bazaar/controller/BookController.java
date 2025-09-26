package com.bookbazaar.book_bazaar.controller;

import com.bookbazaar.book_bazaar.dto.BookDTO;
import com.bookbazaar.book_bazaar.entity.Book;
import com.bookbazaar.book_bazaar.entity.User;
import com.bookbazaar.book_bazaar.mapper.BookMapper;
import com.bookbazaar.book_bazaar.repository.UserRepository;
import com.bookbazaar.book_bazaar.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private UserRepository userRepository;

    // Create book for a specific user
    @PostMapping("/user/{userId}")
    public ResponseEntity<BookDTO> createBookForUser(
            @PathVariable Long userId,
            @RequestBody BookDTO bookDTO) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));

        Book book = BookMapper.toEntity(bookDTO);
        book.setUser(user);

        Book savedBook = bookService.createBook(book);
        return new ResponseEntity<>(BookMapper.toDTO(savedBook), HttpStatus.CREATED);
    }

    // Get all books for a specific user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookDTO>> getBooksByUser(@PathVariable Long userId) {
        List<BookDTO> books = bookService.getBooksByUserId(userId)
                .stream()
                .map(BookMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(books);
    }

    // Get all books (ignores user)
    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        List<BookDTO> books = bookService.getAllBooks()
                .stream()
                .map(BookMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(books);
    }

    // Delete book by ID
    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long bookId) {
        bookService.deleteBook(bookId);
        return ResponseEntity.noContent().build();
    }
}
