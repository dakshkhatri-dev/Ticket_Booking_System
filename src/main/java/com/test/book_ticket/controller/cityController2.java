package com.test.book_ticket.controller;

import com.test.book_ticket.dto.ApiRequestCity;
import com.test.book_ticket.dto.ApiSuccessResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v2")
public class cityController2 {

    public ResponseEntity<ApiSuccessResponse> cityController2(ApiRequestCity apiRequestCity) {

    }
}
