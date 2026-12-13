package com.test.book_ticket.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignUpRequestDto(
        @NotBlank(message = "Name Required")  String name ,

        @NotBlank(message = "Email Required")
        @Email(message = "Invalid Email") String email ,

        @NotBlank(message = "Password Required")
        @Size(min = 9,max=64,message = "Please create minimum 9 word password ")
        String password) {
}
