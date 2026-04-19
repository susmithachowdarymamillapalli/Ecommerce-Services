package com.scalar.userService.UserService.Repositories;

import com.scalar.userService.UserService.Models.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {
    Optional<Token> findByValueAndDeletedAndExpiryAtGreaterThan(String value, Boolean deleted, Date date);
    Optional<Token> findByValueAndDeleted(String value, Boolean deleted);
}
