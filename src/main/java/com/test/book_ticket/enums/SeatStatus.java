package com.test.book_ticket.enums;

public enum SeatStatus {
    AVAILABLE, // if available than  buyer see this
    UNAVAILABLE,   // if damaged then buyer see this
    BOOKED,
    LOCKED ,
    DAMAGED  // if damaged admin see this .
}
