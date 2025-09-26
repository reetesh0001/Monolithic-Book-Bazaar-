package com.bookbazaar.book_bazaar.mapper;

import com.bookbazaar.book_bazaar.dto.UserDTO;
import com.bookbazaar.book_bazaar.entity.User;

import java.util.stream.Collectors;

public class UserMapper {
    public static User toEntity(UserDTO dto) {
        if(dto == null) {return null;}
        User user = new User();
        user.setId(dto.getId());
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setEmail(dto.getEmail());
        return user;
    }
    public static UserDTO toDTO(User user) {
        if(user == null) {return null;}
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setPassword(user.getPassword());
        dto.setEmail(user.getEmail());
        if(user.getBooks() != null){
            dto.setBooks(user.getBooks().stream()
                    .map(BookMapper::toDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }
}
