package org.example.api.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ApiException extends RuntimeException {
  HttpStatus status;

  public ApiException(HttpStatus status, String message) {
    super(message);
    this.status = status;
  }

  ApiException(HttpStatus status, String message, Throwable cause) {
    super(message, cause);
    this.status = status;
  }
}
