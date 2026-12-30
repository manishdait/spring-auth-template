package org.example.api.user;

import java.util.Optional;
import java.util.UUID;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, UUID> {
  @Query("SELECT u FROM User u WHERE u.email = :email")
  @NonNull Optional<User> findByEmail(@Param("email") final @NonNull String email);

  boolean existsByEmail(String email);
}
