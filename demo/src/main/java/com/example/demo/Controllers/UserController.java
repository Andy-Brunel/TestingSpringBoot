package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Models.User;
import com.example.demo.Repos.UserRepository;

@RestController
@RequestMapping("/user") // This creates the URL: http://localhost:8080/user
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // 1. GET Request - Returns all users 
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 2. POST Request - Creates a new user
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = userRepository.save(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED); // Returns 201 Created
    }
}
