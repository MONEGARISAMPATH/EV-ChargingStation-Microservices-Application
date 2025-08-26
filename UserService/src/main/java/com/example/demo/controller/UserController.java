package com.example.demo.controller;

import com.example.demo.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.SignupRequest;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse> signup(@Valid @RequestBody SignupRequest req) {
        logger.info("Signup request for email: {}", req.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(service.signup(req));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@Valid @RequestBody LoginRequest req) {
        logger.info("Login attempt for email: {}", req.getEmail());
        return ResponseEntity.ok(service.login(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<User>> getOneById(@PathVariable Long id) {
        Optional<User> ids = service.getByOneId(id);
        return new ResponseEntity<>(ids, HttpStatus.OK);
    }
    @GetMapping("/users")
    public ResponseEntity<List<User>> getALlUsers() {
       List<User> users =  service.getAllusers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }
}
	


