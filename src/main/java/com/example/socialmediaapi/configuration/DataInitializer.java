package com.example.socialmediaapi.configuration;

import com.example.socialmediaapi.models.Post;
import com.example.socialmediaapi.models.User;
import com.example.socialmediaapi.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            List<User> users = new ArrayList<>();
            for (int i = 1; i <= 100; i++) {
                User user = User.builder()
                        .name("User " + i)
                        .birthDate(LocalDate.now().minusYears(20 + (i % 30)))
                        .post(new ArrayList<>())
                        .build();

                for (int j = 1; j <= 50; j++) {
                    Post post = Post.builder()
                            .description("Post " + j + " by User " + i + " with some extra text to meet validation")
                            .user(user)
                            .build();
                    user.getPost().add(post);
                }
                users.add(user);
            }
            userRepository.saveAll(users);
            System.out.println("Data Initialized: 100 users with 50 posts each.");
        };
    }
}
