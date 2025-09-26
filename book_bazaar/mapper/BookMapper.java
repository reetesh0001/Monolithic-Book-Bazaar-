package com.bookbazaar.book_bazaar.mapper;

import com.bookbazaar.book_bazaar.dto.BookDTO;
import com.bookbazaar.book_bazaar.entity.Book;

public class BookMapper {

    public static Book toEntity(BookDTO dto) {
        if(dto == null) return null;
        Book book = new Book();
        book.setId(dto.getId());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());
        book.setUserId(dto.getUserId());
        return book;
    }

    public static BookDTO toDTO(Book book) {
        if(book == null) return null;
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPrice(book.getPrice());
        dto.setUserId(book.getUserId());
        return dto;
    }
}
