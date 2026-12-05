package com.test.book_ticket;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookTicketApplication {


    private static final Logger log = LoggerFactory.getLogger(BookTicketApplication.class);


    public static void main(String[] args) {
      SpringApplication.run(BookTicketApplication.class, args);

        log.info("|| Application Started ||");
    }

}
