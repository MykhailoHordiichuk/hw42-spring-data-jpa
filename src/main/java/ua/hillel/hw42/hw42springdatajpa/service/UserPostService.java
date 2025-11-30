package ua.hillel.hw42.hw42springdatajpa.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.hillel.hw42.hw42springdatajpa.entity.Post;
import ua.hillel.hw42.hw42springdatajpa.entity.User;
import ua.hillel.hw42.hw42springdatajpa.repository.PostRepository;
import ua.hillel.hw42.hw42springdatajpa.repository.UserRepository;

import java.util.List;

@Service
public class UserPostService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserPostService(UserRepository userRepository,
                           PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Transactional
    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getUsersByName(String name) {
        return userRepository.findByName(name);
    }

    public List<User> getUsersByEmailDomain(String domain) {
        return userRepository.findByEmailEndingWith(domain);
    }

    @Transactional
    public Post createPostForUser(Long userId, Post post) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
        post.setUser(user);
        return postRepository.save(post);
    }

    public List<Post> getPostsByUserId(Long userId) {
        return postRepository.findByUserId(userId);
    }

    @Transactional
    public void createUserAndPostWithRollback(User user, Post post) {
        User savedUser = userRepository.save(user);
        post.setUser(savedUser);
        postRepository.save(post);

        throw new RuntimeException("Test rollback");
    }
}