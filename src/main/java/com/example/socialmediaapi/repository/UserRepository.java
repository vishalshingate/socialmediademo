package com.example.socialmediaapi.repository;

import com.example.socialmediaapi.DTO.UsersDto;
import com.example.socialmediaapi.models.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    // 1. Entity Fetch (Full entity)
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.post")
    List<User> findAllWithPosts();

    // 2. Interface-based Projection
    Page<com.example.socialmediaapi.DTO.UserProjection> findBy(Pageable pageable);


}
