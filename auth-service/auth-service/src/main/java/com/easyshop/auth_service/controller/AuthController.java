package com.easyshop.auth_service.controller;


import com.easyshop.auth_service.dto.request.LoginRequest;
import com.easyshop.auth_service.dto.request.RegisterRequest;
import com.easyshop.auth_service.dto.response.AuthResponse;
import com.easyshop.auth_service.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @GetMapping("/test")
    public ResponseEntity<?> sample(){
        return ResponseEntity.ok("connection is good");
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request){
        authService.register(request);
        return ResponseEntity.ok("User successfully registered");
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        return authService.login(request);
    }



}
