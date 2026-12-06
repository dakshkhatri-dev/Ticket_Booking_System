package com.test.book_ticket.exception;

public class AlreadyExistException extends RuntimeException{
/**
 * use for already exist items like user already exist , update incoming and existing same , something similar or exist
 * */
    public AlreadyExistException(String message){
        super(message);
    }
}
