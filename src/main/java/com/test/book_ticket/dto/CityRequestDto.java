package com.test.book_ticket.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for city post request body
 * */
public record CityRequestDto(@NotBlank(message = "City name is required") String name,
                             @NotNull(message = "State_Id is required") Long state_id){
}
