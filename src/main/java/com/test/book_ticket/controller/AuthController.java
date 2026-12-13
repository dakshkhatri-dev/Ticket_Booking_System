package com.test.book_ticket.controller;

import com.test.book_ticket.dto.ApiSuccessResponse;
import com.test.book_ticket.dto.LoginReqDto;
import com.test.book_ticket.dto.OtpVerificatinReqDto;
import com.test.book_ticket.dto.SignUpRequestDto;
import com.test.book_ticket.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
@RequestMapping("/api/v1")
public class AuthController {

    private final AuthService accountService;
    public AuthController(AuthService accountService) {
        this.accountService = accountService;
    }


    @PostMapping("/signup")
    public ResponseEntity<String> createAccount(@Valid @RequestBody SignUpRequestDto signUpRequestDto){
          String response =   accountService.addCredentials(signUpRequestDto);
          return ResponseEntity.ok(response);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verify (@Valid @RequestBody OtpVerificatinReqDto req){
             String response = accountService.verifyOtp(req.email().toLowerCase(Locale.ROOT).trim(),req.otp());
             if(response.equals("SUCCESS")){
                 return ResponseEntity.ok(response);
             }
             return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @PostMapping("/login")
    public ResponseEntity<ApiSuccessResponse<String>> login (@Valid @RequestBody LoginReqDto request){
        String token =  accountService.login(request.email().trim().toLowerCase(Locale.ROOT), request.password().trim());
        return ResponseEntity.ok(new ApiSuccessResponse<>("LOGIN_SUCCESS", token));
    }
}
