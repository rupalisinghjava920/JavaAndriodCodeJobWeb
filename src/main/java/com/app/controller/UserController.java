package com.app.controller;

import com.app.entity.User;
import com.app.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // REGISTER API
    @PostMapping(value = "/api/register", consumes = "application/json" )
    public String registerUser(@Valid @RequestBody User user) {

        // validation
        if (user.getName() == null || user.getName().isEmpty() ||
                user.getEmail() == null || user.getEmail().isEmpty() ||
                user.getPassword() == null || user.getPassword().isEmpty()) {

            return "All fields are required!";
        }

        if (!user.getEmail().contains("@")) {
            return "Invalid email!";
        }

        if (user.getPassword().length() < 4) {
            return "Password too short!";
        }

        // check email exists
        User existing = userRepository.findByEmail(user.getEmail());

        if (existing != null) {
            return "Email already exists!";
        }

        userRepository.save(user);
        return "User Registered Successfully";
    }

    @PostMapping(value = "/api/login", consumes = "application/json")
    public String loginUser(@RequestBody User user) {

        User existing = userRepository.findByEmail(user.getEmail());

        if (existing == null) {
            return "User not found!";
        }

        if (!existing.getPassword().equals(user.getPassword())) {
            return "Wrong password!";
        }

        // 👇 role check
        if(!existing.getRole().equals(user.getRole())){
            return "Invalid role!";
        }

        return "Login Successful (" + existing.getRole() + ")";
    }
}
