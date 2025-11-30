package ua.hillel.hw42.hw42springdatajpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.hillel.hw42.hw42springdatajpa.entity.User;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByName(String name);

    List<User> findByEmailEndingWith(String domain);
}