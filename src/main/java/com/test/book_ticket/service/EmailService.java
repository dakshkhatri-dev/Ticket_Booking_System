package com.test.book_ticket.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    /// Main Tool to Send Mail ///
    private final JavaMailSender mailSender;
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Value("${spring.mail.username}")
    private String from ;

    /// It is an Asynchronous Method, Use SimpleMessage to create message , mail sender email ///
    @Async
    public void  toSendOtp(String to , String otp){
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(from);
            message.setTo(to);
            message.setSubject("Your verification code");
            message.setText("Your OTP is " + otp + ". It expires in 5 minutes.");
            mailSender.send(message);
            log.info("OTP email sent ");

        } catch (MailException e) {
            log.error("Failed to send OTP email to ",  e);
        }
    }
}
