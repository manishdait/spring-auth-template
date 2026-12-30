package org.example.api.user;

import jakarta.annotation.Nonnull;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserPrincipalService implements UserDetailsService {
  private final UserRepository repository;

  @Override
  public @Nonnull UserDetails loadUserByUsername(@Nonnull String username)
      throws UsernameNotFoundException {
    Objects.requireNonNull(username, "username must not be null");
    final var user =
        repository
            .findByEmail(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    return UserPrincipal.fromUser(user);
  }
}
