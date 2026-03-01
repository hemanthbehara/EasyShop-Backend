package com.easyshop.auth_service.service;


import com.easyshop.auth_service.dto.request.LoginRequest;
import com.easyshop.auth_service.dto.request.RegisterRequest;
import com.easyshop.auth_service.dto.response.AuthResponse;
import com.easyshop.auth_service.entity.Users;
import com.easyshop.auth_service.repository.UserRepository;
import com.easyshop.auth_service.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }



    public void register(RegisterRequest request){

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already taken");
        }

        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");  // Hardcode role during registration

        userRepository.save(user);
    };

    public AuthResponse login (LoginRequest request){
        //validate the user
        //generate token and return the response

        Users user = userRepository.findByUsername(request.getUsername()).orElseThrow(()->new RuntimeException("user not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        AuthResponse auth = new AuthResponse();
        String token = jwtUtil.generatoken(user.getUsername(), user.getUserId(), user.getRole());
        auth.setToken(token);

        return auth;
    };
}
