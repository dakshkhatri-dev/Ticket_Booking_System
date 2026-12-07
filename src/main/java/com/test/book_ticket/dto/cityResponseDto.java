package com.test.book_ticket.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for Post response data , for update request and response , for get each entity .*/
public record cityResponseDto(
        @NotNull(message = "city ID is required")  Long Id ,
        @NotBlank(message = "City name is required") String name ,
        @NotBlank(message = "State is required") String state) {
}
