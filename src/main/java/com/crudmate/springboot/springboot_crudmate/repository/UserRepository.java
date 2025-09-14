package com.crudmate.springboot.springboot_crudmate.repository;

import com.crudmate.springboot.springboot_crudmate.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}