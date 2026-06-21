package com.naresh.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.naresh.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    User findByEmailAndPassword(String email, String password);

}