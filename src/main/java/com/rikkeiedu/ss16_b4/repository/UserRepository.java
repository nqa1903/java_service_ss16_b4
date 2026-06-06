package com.rikkeiedu.ss16_b4.repository;

import com.rikkeiedu.ss16_b4.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository
        extends JpaRepository<User, Long> {

    Optional<User> findByUsername(
            String username
    );
}