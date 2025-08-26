package com.example.demo.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.SignupRequest;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.securityrealted.JwtUtil;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
	
	private static final Logger log=LoggerFactory.getLogger(UserService.class);

	private  UserRepository userRepo;
    private  JwtUtil jwtUtil;
    private  PasswordEncoder encoder;
    private  AuthenticationManager authenticationManager;
    
    
	public UserService(UserRepository userRepo, JwtUtil jwtUtil, PasswordEncoder encoder,
			AuthenticationManager authenticationManager) {
		super();
		this.userRepo = userRepo;
		this.jwtUtil = jwtUtil;
		this.encoder = encoder;
		this.authenticationManager = authenticationManager;
	}

	public ApiResponse signup(@Valid SignupRequest req) {
        if (userRepo.findByEmail(req.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPhone(req.getPhone());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(req.getRole());
        userRepo.save(user);
        return new ApiResponse(201, "User registered successfully", null);
    }

    public ApiResponse login(@Valid LoginRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        return new ApiResponse(200, "Login successful", token);
    }
    public Optional<User> getByOneId(Long id){
      return  userRepo.findById(id);
    }
    public List<User> getAllusers(){
        return userRepo.findAll();
    }

}



