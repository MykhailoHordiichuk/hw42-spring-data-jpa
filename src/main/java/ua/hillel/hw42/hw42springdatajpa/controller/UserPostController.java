package ua.hillel.hw42.hw42springdatajpa.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.hillel.hw42.hw42springdatajpa.entity.Post;
import ua.hillel.hw42.hw42springdatajpa.entity.User;
import ua.hillel.hw42.hw42springdatajpa.service.UserPostService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserPostController {

    private final UserPostService userPostService;

    public UserPostController(UserPostService userPostService) {
        this.userPostService = userPostService;
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@RequestBody User request) {
        User created = userPostService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/users/by-name")
    public List<User> getUsersByName(@RequestParam String name) {
        return userPostService.getUsersByName(name);
    }

    @GetMapping("/users/by-domain")
    public List<User> getUsersByDomain(@RequestParam String domain) {
        return userPostService.getUsersByEmailDomain(domain);
    }

    @PostMapping("/users/{userId}/posts")
    public ResponseEntity<Post> createPostForUser(
            @PathVariable Long userId,
            @RequestBody Post request
    ) {
        Post created = userPostService.createPostForUser(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/users/{userId}/posts")
    public List<Post> getPostsByUser(@PathVariable Long userId) {
        return userPostService.getPostsByUserId(userId);
    }
}