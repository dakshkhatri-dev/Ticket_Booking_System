package com.test.book_ticket;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

import javax.crypto.SecretKey;


@SpringBootApplication
@EnableAsync
public class BookTicketApplication {


    private static final Logger log = LoggerFactory.getLogger(BookTicketApplication.class);


    public static void main(String[] args) {
        SpringApplication.run(BookTicketApplication.class, args);

        log.info("|| Application Started ||");

    }
}
