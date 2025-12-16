package com.infosys_springboot.e_waste.controller;

import com.infosys_springboot.e_waste.config.JwtUtil;
import com.infosys_springboot.e_waste.dto.*;
import com.infosys_springboot.e_waste.entity.User;
import com.infosys_springboot.e_waste.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;


    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(userService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

        User user = userService.login(request);

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        return ResponseEntity.ok(
                new LoginResponse(token, user.getRole().name())
        );
    }

}
