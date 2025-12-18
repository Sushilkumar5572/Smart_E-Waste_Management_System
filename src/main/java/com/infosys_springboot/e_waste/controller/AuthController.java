package com.infosys_springboot.e_waste.controller;

import com.infosys_springboot.e_waste.config.JwtUtil;
import com.infosys_springboot.e_waste.dto.*;
import com.infosys_springboot.e_waste.entity.User;
import com.infosys_springboot.e_waste.service.OtpService;
import com.infosys_springboot.e_waste.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final OtpService otpService;

    @PreAuthorize("HasRole('ADMIN')")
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

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestBody SendOtpRequest request) {
        otpService.sendOtp(request.getEmail());
        return ResponseEntity.ok("OTP sent successfully");
    }

    @PostMapping("/verify-otp-register")
    public ResponseEntity<?> verifyOtpAndRegister(
            @RequestBody VerifyOtpRegisterRequest request) {

        boolean verified = otpService.verifyOtp(
                request.getEmail(),
                request.getOtp()
        );

        if (!verified) {
            return ResponseEntity.badRequest().body("OTP verification failed");
        }

        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.setName(request.getName());
        registerRequest.setEmail(request.getEmail());
        registerRequest.setPassword(request.getPassword());
        registerRequest.setRole(request.getRole());

        return ResponseEntity.ok(
                userService.register(registerRequest)
        );
    }



}
