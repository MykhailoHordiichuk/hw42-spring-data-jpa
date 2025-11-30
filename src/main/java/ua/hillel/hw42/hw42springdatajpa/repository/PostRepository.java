package ua.hillel.hw42.hw42springdatajpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.hillel.hw42.hw42springdatajpa.entity.Post;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByUserId(Long userId);
}