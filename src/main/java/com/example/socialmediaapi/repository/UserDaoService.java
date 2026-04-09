package com.example.socialmediaapi.repository;

import com.example.socialmediaapi.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserDaoService extends JpaRepository<User, Integer> {
    // Standard JPA methods are automatically available:
    // findAll(), findById(), save(), deleteById()

    @Query("SELECT u FROM User u LEFT JOIN FETCH u.post")
    List<User> findAllWithPosts();
}
