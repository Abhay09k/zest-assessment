package com.zest.productapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zest.productapi.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	  Optional<User> findByUsername(String username);
}
