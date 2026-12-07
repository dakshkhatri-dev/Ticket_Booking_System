package com.test.book_ticket.dto;

import jakarta.validation.constraints.NotBlank;
/**
 * DTO for city post request body
 * */
public record cityRequestDto(@NotBlank(message = "City name is required") String name,
                             @NotBlank(message = "State is required") String state){
}
