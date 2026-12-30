package org.example.api.security;

import java.time.Instant;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.example.api.user.UserPrincipal;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JwtService {
  private final Long expiration = 1800L;

  private final JwtEncoder jwtEncoder;

  public String generateToken(final @NonNull UserPrincipal user) {
    var now = Instant.now();

    var claims =
        JwtClaimsSet.builder()
            .subject(user.getEmail())
            .issuedAt(now)
            .expiresAt(now.plusSeconds(expiration))
            .issuer("spring-auth-template")
            .claim(
                "authorities",
                user.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList())
            .build();

    var jwt = jwtEncoder.encode(JwtEncoderParameters.from(claims));
    return jwt.getTokenValue();
  }
}
