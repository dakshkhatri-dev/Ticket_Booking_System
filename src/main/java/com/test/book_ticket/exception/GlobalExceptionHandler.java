package com.test.book_ticket.exception;

import com.test.book_ticket.dto.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    //Custom
    @ExceptionHandler(AlreadyExistException.class)
    public ResponseEntity<ApiErrorResponse> HandleAlreadyExistException(AlreadyExistException e){

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiErrorResponse(e.getMessage(), "ALREADY_EXISTS"));
    }

    //Custom
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiErrorResponse> HandleNotFoundException(NotFoundException e){

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiErrorResponse(e.getMessage(), "NOT_FOUND"));
    }

    //Validation java provides / in built
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> methodArgumentNotValidException(MethodArgumentNotValidException e){



        String message = e.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiErrorResponse(message,  "VALIDATION_ERROR"));
    }



}
