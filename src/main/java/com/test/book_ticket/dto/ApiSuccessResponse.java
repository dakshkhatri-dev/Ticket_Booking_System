package com.test.book_ticket.dto;

public record ApiSuccessResponse<T>(T message ,T data) {
}
