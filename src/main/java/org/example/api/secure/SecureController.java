package org.example.api.secure;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class SecureController {
  @GetMapping("/me")
  public ResponseEntity<Map<String, String>> me(Authentication authentication) {
    return ResponseEntity.ok(Map.of("message", "Hello, Logged in as " + authentication.getName()));
  }
}
