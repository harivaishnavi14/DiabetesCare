
package com.diabetescare.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.User;
import com.diabetescare.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {

        Optional<User> existingUser =
                userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            return ResponseEntity.badRequest()
                    .body("Email already registered");
        }

        User savedUser = userRepository.save(user);
        savedUser.setPassword(null);

        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginUser) {

        Optional<User> user =
                userRepository.findByEmailAndPassword(
                        loginUser.getEmail(),
                        loginUser.getPassword()
                );

        if (user.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Invalid email or password");
        }

        User loggedInUser = user.get();
        loggedInUser.setPassword(null);

        return ResponseEntity.ok(loggedInUser);
    }

    @GetMapping("/patients")
    public ResponseEntity<?> getPatients() {

        List<Map<String, Object>> patients =
                userRepository.findByRoleIgnoreCase("PATIENT")
                        .stream()
                        .map(user -> {
                            Map<String, Object> patient =
                                    new java.util.LinkedHashMap<>();

                            patient.put("id", user.getId());
                            patient.put("fullName", user.getFullName());
                            patient.put("email", user.getEmail());
                            patient.put("age", user.getAge());
                            patient.put("role", user.getRole());

                            return patient;
                        })
                        .collect(Collectors.toList());

        return ResponseEntity.ok(patients);
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {

        List<Map<String, Object>> users =
                userRepository.findAll()
                        .stream()
                        .map(user -> {
                            Map<String, Object> data =
                                    new java.util.LinkedHashMap<>();

                            data.put("id", user.getId());
                            data.put("fullName", user.getFullName());
                            data.put("email", user.getEmail());
                            data.put("age", user.getAge());
                            data.put("role", user.getRole());

                            return data;
                        })
                        .collect(Collectors.toList());

        return ResponseEntity.ok(users);
    }
}
