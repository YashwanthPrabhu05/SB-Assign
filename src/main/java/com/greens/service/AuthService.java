package com.greens.service;

import com.greens.model.User;
import com.greens.repository.UserRepository;
import com.greens.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

	 private final UserRepository userRepository;
	    private final PasswordEncoder passwordEncoder;
	    private final JwtUtil jwtUtil;

	    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
	        this.userRepository = userRepository;
	        this.passwordEncoder = passwordEncoder;
	        this.jwtUtil = jwtUtil;
	    }

	    public String register(String username, String password) {
	        if (userRepository.existsByUsername(username)) {
	            throw new RuntimeException("Username already exists");
	        }
	        User user = new User();
	        user.setUsername(username);
	        user.setPassword(passwordEncoder.encode(password));
	        userRepository.save(user);
	        return jwtUtil.generateToken(username);
	    }

	    public String login(String username, String password) {
	        User user = userRepository.findByUsername(username)
	                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
	        if (!passwordEncoder.matches(password, user.getPassword())) {
	            throw new RuntimeException("Invalid credentials");
	        }
	        return jwtUtil.generateToken(username);
	    }
}
