package com.richard.users.infrastructure.persistence.repositories;

import com.richard.users.infrastructure.persistence.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
}
