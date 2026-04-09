package com.example.socialmediaapi.service;

import com.example.socialmediaapi.DTO.UsersDto;
import com.example.socialmediaapi.models.User;
import com.example.socialmediaapi.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(User user){
        return userRepository.save(user);
    }

    public Optional<User> findById(Integer id){
       return userRepository.findById(id);
    }

    public Page<com.example.socialmediaapi.DTO.UserProjection> findAllProjected(Pageable pageable) {
        return userRepository.findBy(pageable);
    }

    public List<User> findAll() {
        return userRepository.findAllWithPosts();
    }

    public void deleteById(Integer id){
        userRepository.deleteById(id);
    }
}
