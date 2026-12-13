package com.test.book_ticket.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginReqDto(@NotBlank(message = "Email Required") String email,

                          @NotBlank(message = "Password needed") String password) {
}
