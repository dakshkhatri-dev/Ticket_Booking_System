package com.test.book_ticket.dto;

import jakarta.validation.constraints.NotBlank;
/**
 * DTO for city post request body
 * */
public record CityRequestDto(@NotBlank(message = "City name is required") String name,
                             @NotBlank(message = "State_Id is required") Long state_id){
}
