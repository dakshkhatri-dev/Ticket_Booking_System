package com.test.book_ticket.dto;

public record ApiSuccessResponse<T>(String message ,T data) {
}
