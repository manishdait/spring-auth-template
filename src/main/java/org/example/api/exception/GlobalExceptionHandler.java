package org.example.api.exception;

import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ApiException.class)
  public ResponseEntity<ErrorResponse> handleApiExceptions(
      ApiException e, HttpServletRequest request) {
    return ResponseEntity.status(e.getStatus())
        .body(
            new ErrorResponse(
                Instant.now(), e.getMessage(), e.getStatus().value(), request.getRequestURI()));
  }

  @ExceptionHandler(BadCredentialsException.class)
  public ResponseEntity<ErrorResponse> handleBadCredential(
      BadCredentialsException e, HttpServletRequest request) {
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
        .body(
            new ErrorResponse(
                Instant.now(),
                "Invalid username or password",
                HttpStatus.UNAUTHORIZED.value(),
                request.getRequestURI()));
  }
}
