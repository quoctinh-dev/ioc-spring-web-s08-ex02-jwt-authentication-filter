package com.example.securitydemo.repository;

import com.example.securitydemo.entity.User;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {
    private final List<User> users = Arrays.asList(
            new User(1L, "admin", "$2a$10$vVum6fiRgICjWM6E8VKrMe.HNH4nLYBHVfsF7uD84BV1X4L8yd/nO", "ADMIN"),
            new User(2L, "user", "$2a$10$vVum6fiRgICjWM6E8VKrMe.HNH4nLYBHVfsF7uD84BV1X4L8yd/nO", "USER")
    );

    public Optional<User> findByUsername(String username) {
        return users.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst();
    }
}