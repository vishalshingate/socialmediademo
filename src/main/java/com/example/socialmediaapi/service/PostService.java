package com.example.socialmediaapi.service;

import com.example.socialmediaapi.models.Post;
import com.example.socialmediaapi.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    private PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post save(Post post){
        return postRepository.save(post);
    }

    public List<Post> findPostsByUserId(Long id){
        return postRepository.findAllByUserId(id);
    }
}
