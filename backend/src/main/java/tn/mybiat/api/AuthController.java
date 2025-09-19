package tn.mybiat.api;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import tn.mybiat.dto.AuthDtos;
import tn.mybiat.security.JwtService;
import tn.mybiat.user.User;
import tn.mybiat.user.UserRepository;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import tn.mybiat.config.SecurityConfig.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Auth", description = "Endpoints pour l'authentification")
public class AuthController {
  private final UserRepository users;
  private final PasswordEncoder encoder;
  private final JwtService jwt;


  public AuthController(UserRepository users, PasswordEncoder encoder, JwtService jwt) {
    this.users = users;
    this.encoder = encoder;
    this.jwt = jwt;
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody AuthDtos.LoginRequest loginRequest) {
    var u = users.findByEmail(loginRequest.email()).orElse(null);

    if (u != null) {
      System.out.println("Input password: " + loginRequest.password());
      System.out.println("Stored hash: " + u.getPassword_hash());
      System.out.println("Matches: " + BCrypt.checkpw(loginRequest.password(), u.getPassword_hash()));
    }

    // Utilisation de BCrypt directement
    if (u == null || !BCrypt.checkpw(loginRequest.password(), u.getPassword_hash())) {
      return ResponseEntity.status(401).body("Invalid credentials");
    }

    var roles = Arrays.stream(u.getRole().split(",")).map(String::trim).toList();
    var access = jwt.issueAccess(u.getEmail(), roles);
    var refresh = jwt.issueRefresh(u.getEmail());
    return ResponseEntity.ok(new AuthDtos.TokenPair(access, refresh));
  }


  @PostMapping("/refresh")
  public ResponseEntity<?> refresh(@RequestBody AuthDtos.RefreshRequest req) {
    try {
      var jws = jwt.parse(req.refreshToken());
      var username = jws.getBody().getSubject();
      var u = users.findByEmail(username).orElse(null);
      var roles = Arrays.stream(u.getRole().split(",")).map(String::trim).toList();
      var access = jwt.issueAccess(username, roles);
      var refresh = jwt.issueRefresh(username);
      return ResponseEntity.ok(new AuthDtos.TokenPair(access, refresh));
    } catch (Exception e) {
      return ResponseEntity.status(401).body("Invalid refresh token");
    }
  }
  @GetMapping("/whoami")
  public Map<String, Object> whoami(Authentication auth) {
    return Map.of(
            "principal", auth.getName(),
            "authorities", auth.getAuthorities()
    );
  }


}
