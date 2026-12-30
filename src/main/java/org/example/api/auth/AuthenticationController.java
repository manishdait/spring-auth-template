package org.example.api.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AuthenticationController {
  private final AuthenticationService service;

  @PostMapping("/sign-up")
  public ResponseEntity<AuthenticationResponse> registerUser(
      @RequestBody RegistrationRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.registerUser(request));
  }

  @PostMapping("/login")
  public ResponseEntity<AuthenticationResponse> authenticateUser(
      @RequestBody AuthenticationRequest request) {
    return ResponseEntity.ok(service.authenticateUser(request));
  }
}
