package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@RestController
@RequestMapping("/api/users")   // ✅ REQUIRED
public class UserController {

    @Autowired
    private UserRepo userRepo;

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return new ResponseEntity<>(userRepo.save(user), HttpStatus.CREATED);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {   // ✅ REQUIRED
        return userRepo.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Long id,    // ✅ REQUIRED
            @RequestBody User user) {
        user.setId(id);
        return userRepo.save(user);
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role) { // ✅ REQUIRED
        List<User> users = userRepo.findByRole(role);
        if (users.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No users found with role: " + role);
        }
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/username/{username}/role/{role}")
    public List<User> getUserByUsernameAndRole(@PathVariable String username, @PathVariable String role) {
        return userRepo.findByUsernameAndRole(username, role);
    }
}


