package com.example.paymentgateway.Service;

import com.example.paymentgateway.Entity.Role;
import com.example.paymentgateway.Entity.User;
import com.example.paymentgateway.Repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public String register(User user) {

        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            return "User already exists";
        }

        user.setPassword(encoder.encode(user.getPassword()));

        // Default role USER unless admin email
        if (user.getEmail().equalsIgnoreCase("admin@gmail.com")) {
            user.setRole(Role.ADMIN);
        } else {
            user.setRole(Role.USER);
        }

        userRepo.save(user);
        return "User registered successfully";
    }

    public String login(String email, String password) {

        User user = userRepo.findByEmail(email).orElse(null);

        if (user == null) {
            return "User not found";
        }

        if (!encoder.matches(password, user.getPassword())) {
            return "Invalid password";
        }

        // Admin email check
        if (email.equalsIgnoreCase("admin@gmail.com")) {
            user.setRole(Role.ADMIN);
        } else {
            user.setRole(Role.USER);
        }

        return "Login successful";
    }

    public String resetPassword(String email, String newPassword) {

        User user = userRepo.findByEmail(email).orElse(null);

        if (user == null) {
            return "User not found";
        }

        user.setPassword(encoder.encode(newPassword));
        userRepo.save(user);

        return "Password updated successfully";
    }
}