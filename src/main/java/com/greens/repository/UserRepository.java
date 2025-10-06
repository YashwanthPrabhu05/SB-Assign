package com.greens.repository;
import com.greens.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public class UserRepository  extends JpaRepository<User, Long>{

    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
}