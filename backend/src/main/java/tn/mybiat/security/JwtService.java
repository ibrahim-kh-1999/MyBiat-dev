package tn.mybiat.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Component
public class JwtService {
  private final SecretKey key;
  private final long expirationMinutes;
  private final long refreshExpMinutes;

  public JwtService(@Value("${mybiat.jwt.secret}") String secret,
                    @Value("${mybiat.jwt.expirationMinutes}") long exp,
                    @Value("${JWT_REFRESH_EXP_MIN:43200}") long refreshExpMinutes){
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expirationMinutes = exp;
    this.refreshExpMinutes = refreshExpMinutes;
  }

  public String generate(String subject, Map<String, Object> claims) {
    Instant now = Instant.now();
    return Jwts.builder()
        .subject(subject)
        .claims(claims)
        .issuedAt(Date.from(now))
        .expiration(Date.from(now.plusSeconds(expirationMinutes * 60)))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public String issueAccess(String subject, List<String> role) {
    Instant now = Instant.now();
    return Jwts.builder()
            .setSubject(subject)
            .addClaims(Map.of("role", role))
            .setIssuedAt(Date.from(now))
            .setExpiration(Date.from(now.plusSeconds(expirationMinutes * 60)))
            .signWith(key, SignatureAlgorithm.HS256)
            .compact();
  }

  public String issueRefresh(String subject) {
    Instant now = Instant.now();
    return Jwts.builder()
            .setSubject(subject)
            .setIssuedAt(Date.from(now))
            .setExpiration(Date.from(now.plusSeconds(refreshExpMinutes * 60)))
            .signWith(key, SignatureAlgorithm.HS256)
            .compact();
  }

  public Jws<Claims> parse(String token) {
    return Jwts.parser().setSigningKey(key).build().parseClaimsJws(token);
  }

}
