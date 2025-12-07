package com.womensafety.womensafety_backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.womensafety.womensafety_backend.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
