package com.test.book_ticket.dto;

/**
 * DTO for Post response data , for update request and response , for get each entity .*/
public record CityResponseDto(
         Long id,
         String name ,
        String state) {
}
