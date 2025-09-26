package com.bookbazaar.book_bazaar.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class UserDTO {

    private Long id;
    @NotBlank(message = "Username is mandatory")
    @Size(min = 6,message = "Username should have minimum 6 characters")
    private String username;
    @NotBlank(message = "Password is mandatory")
    @Size(min = 6,message = "Password should have minimum 6 characters")
    private String password;
    @Email @NotBlank(message = "Email is mandatory")
    private String email;
    List<BookDTO> books;
}
