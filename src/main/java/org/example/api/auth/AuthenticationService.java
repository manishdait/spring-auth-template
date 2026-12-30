package org.example.api.auth;

import java.util.Objects;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.api.exception.ApiException;
import org.example.api.security.JwtService;
import org.example.api.user.User;
import org.example.api.user.UserPrincipal;
import org.example.api.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationService {
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;

  @Transactional
  @NonNull AuthenticationResponse registerUser(final @NonNull RegistrationRequest request) {
    log.info("Registering user with request: {}", request);
    Objects.requireNonNull(request, "request must not be null");

    if (userRepository.existsByEmail(request.email())) {
      throw new ApiException(HttpStatus.CONFLICT, "Email already exist");
    }

    var user =
        userRepository.save(
            User.builder()
                .name(request.name())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .build());

    var token = jwtService.generateToken(UserPrincipal.fromUser(user));
    return new AuthenticationResponse(token);
  }

  @Transactional(readOnly = true)
  @NonNull AuthenticationResponse authenticateUser(final @NonNull AuthenticationRequest request) {
    log.info("Attempting to authenticate user: {}", request.email());
    Objects.requireNonNull(request, "request must not be null");

    final var authentication =
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.email(), request.password()));
    final var user = (UserPrincipal) authentication.getPrincipal();

    final var token = jwtService.generateToken(user);
    return new AuthenticationResponse(token);
  }
}
