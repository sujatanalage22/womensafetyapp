package com.womensafety.womensafety_backend.controller;

import com.womensafety.womensafety_backend.model.User;
import com.womensafety.womensafety_backend.repo.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserRepository userRepo;

    public AuthController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @PostMapping("/login")
    public User login(@RequestBody User loginUser) {
        User user = userRepo.findByEmail(loginUser.getEmail());
        if (user != null && user.getPassword().equals(loginUser.getPassword())) {
            return user;
        }
        return null;
    }
}
