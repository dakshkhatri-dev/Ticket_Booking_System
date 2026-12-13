package com.test.book_ticket.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
@Getter
@Setter
@NoArgsConstructor
public class AccountMapDto {
    /// IMMutable Fields ///
  private String name;
   private String email;
    private String passwordHash;
    private String otpHash;
   private Instant expiresAt;
   private int attempts;
  private Instant lastSentAt;

}
