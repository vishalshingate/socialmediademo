package com.example.socialmediaapi.controllers;

import com.example.socialmediaapi.models.Post;
import com.example.socialmediaapi.models.User;
import com.example.socialmediaapi.repository.PostRepository;
import com.example.socialmediaapi.service.PostService;
import com.example.socialmediaapi.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
public class PostController {
    private final UserService userService;
    private PostService postService;

    public PostController(PostService postService, UserService userService){
        this.postService = postService;
        this.userService = userService;
    }

    @PostMapping("/users/{id}/posts")
    public ResponseEntity<?> createPost(@PathVariable Long id,  @Valid @RequestBody Post post){
        Optional<User> user = userService.findById(Math.toIntExact(id));
        if(user.isEmpty()) {
            throw new UserNotFoundException("User not found id: "+id);
        }
        post.setUser(user.get());
        Post savedPost = postService.save(post);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(savedPost.getId())
            .toUri();

        return ResponseEntity.created(location).body(savedPost);
    }

    @GetMapping("/users/{id}/posts")
    public List<Post> findPosts(@PathVariable Long id){
        return postService.findPostsByUserId(id);
    }

}
