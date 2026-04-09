package com.example.socialmediaapi.controllers;

import com.example.socialmediaapi.models.User;
import com.example.socialmediaapi.repository.UserDaoService;
import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


public class UserControllermanual {

    private final UserDaoService service;

    public UserControllermanual(UserDaoService service) {
        this.service = service;
    }

    @GetMapping("/test/users")
    public List<User> retrieveAllUsers(){
        return service.findAllWithPosts();
    }

    @DeleteMapping("/test/users/{id}")
    public ResponseEntity<?> deleteUsers(@PathVariable int id){
        if(!service.existsById(id)){
            throw new UserNotFoundException("User not found id: "+ id);
        }
        service.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    //http://localhost:8083/users/
    //EntityModel
    //WebMvcLinkBuilder

    @GetMapping("/test/users/{id}")
    public EntityModel<?> retrieveUserById(@PathVariable int id){
        Optional<User> user = service.findById(id);
        if(user.isEmpty()){
            throw new UserNotFoundException("User not found id: "+ id);
        }
        EntityModel <User> entityModel = EntityModel.of(user.get());
        WebMvcLinkBuilder link = linkTo(methodOn(this.getClass()).retrieveAllUsers());
        entityModel.add(link.withRel("all-users"));
        return entityModel;
    }




    @PostMapping("/test/users")
    public ResponseEntity<?> createUser(@Valid @RequestBody User user){
        User created = service.save(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(user.getId())
            .toUri();
        return ResponseEntity.created(location).body(created);
    }

}
