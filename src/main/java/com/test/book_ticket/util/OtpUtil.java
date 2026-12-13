package com.test.book_ticket.util;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class OtpUtil {

    private static final SecureRandom random = new SecureRandom();

    private  final BCryptPasswordEncoder passwordEncoder ;
                   public OtpUtil(BCryptPasswordEncoder passwordEncoder) {
                       this.passwordEncoder = passwordEncoder;
                   }


    public String generateOtp(){
        return String.format("%06d", random.nextInt(1000000));
    }


    public String toHash(String data){
        return  passwordEncoder.encode(data);
    }


    public boolean verifyOtp(String otp, String hash){
                       return passwordEncoder.matches(otp,hash);
    }
}
