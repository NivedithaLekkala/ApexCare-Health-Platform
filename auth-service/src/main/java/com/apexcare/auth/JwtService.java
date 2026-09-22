package com.apexcare.auth;
import java.util.Date;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
 private final SecretKey key=Keys.hmacShaKeyFor("ApexCareJwtSecretKeyForDemoOnly123456789".getBytes());
 public String generate(String username,String role){
  return Jwts.builder().subject(username).claim("role",role)
   .issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+86400000))
   .signWith(key).compact();
 }
}
