package com.example.demo.jws_session16_bai4.repository;

import com.example.demo.jws_session16_bai4.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}
