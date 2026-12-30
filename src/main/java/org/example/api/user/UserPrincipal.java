package org.example.api.user;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import lombok.Getter;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Getter
public class UserPrincipal implements UserDetails {
  private final UUID id;
  private final String email;
  private final String password;
  private final List<GrantedAuthority> authorities;

  private UserPrincipal(
      @NonNull UUID id,
      @NonNull String email,
      @NonNull String password,
      @NonNull List<GrantedAuthority> authorities) {
    this.id = id;
    this.email = email;
    this.password = password;
    this.authorities = authorities;
  }

  public static UserPrincipal fromUser(final @NonNull User user) {
    Objects.requireNonNull(user, "user must not be null");
    return new UserPrincipal(
        user.getId(),
        user.getEmail(),
        user.getPassword(),
        List.of(new SimpleGrantedAuthority("ROLE_USER")));
  }

  @Override
  public @NonNull Collection<? extends GrantedAuthority> getAuthorities() {
    return this.authorities;
  }

  @Override
  public @NonNull String getUsername() {
    return this.email;
  }
}
