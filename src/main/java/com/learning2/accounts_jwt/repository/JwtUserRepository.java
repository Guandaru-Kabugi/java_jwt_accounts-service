package com.learning2.accounts_jwt.repository;

import com.learning2.accounts_jwt.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JwtUserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
