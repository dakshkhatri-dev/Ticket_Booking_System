package com.test.book_ticket.security;

import com.test.book_ticket.entity.Account;
import com.test.book_ticket.util.BlackListTokenUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;
import java.util.UUID;


@Service
public class JwtService {

    private final SecretKey key;
    private final long  expirationTime;
    private final BlackListTokenUtil blackListTokenUtil;

    public JwtService(@Value("${jwt.secret}") String secret,
                      @Value("${jwt.expiration}") long  expirationTime,
                      BlackListTokenUtil blackListTokenUtil) {
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expirationTime = expirationTime;
        this.blackListTokenUtil = blackListTokenUtil;
    }

  /**
 * Key generation - byte
 * Key Encoding - String
 * Key Decoding - byte
 * Key sign Token - build as a string
  */


        public String generateToken(Account user) {
           Date now = new Date();
            return Jwts.builder()
                    .id(UUID.randomUUID().toString())
                    .claim("user_id",user.getId())
                    .claim("role", user.getRole().name())
                    .signWith(key)
                    .issuedAt(now)
                    .expiration(new Date(now.getTime()+expirationTime))
                    .compact();
        }

        private Claims parseToken(String token) {

            return Jwts.parser()
                    .verifyWith(key)   /// verify against what - key my secret
                    .build()
                    .parseSignedClaims(token) /// verify this against my key, also auto check expiration .
                    .getPayload();
        }

        public boolean isValidToken(String token) {
            try {
                Claims claims = parseToken(token);
                return !blackListTokenUtil.isBlackList(claims.getId());
            } catch (JwtException | IllegalArgumentException e) {
                return false;
            }
        }

        public Long getUserId(String token) {
            Claims claims = parseToken(token);
            return claims.get("user_id", Long.class);
        }


        public List<GrantedAuthority> getRole(String token) {
            String role= parseToken(token).get("role", String.class);
            return List.of(new SimpleGrantedAuthority("ROLE_" + role));  //  Ai generated need to study .
        }
}
