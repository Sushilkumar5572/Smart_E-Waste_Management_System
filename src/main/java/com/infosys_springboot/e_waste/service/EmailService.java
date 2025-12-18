package com.infosys_springboot.e_waste.service;

public interface EmailService {
    void sendOtp(String email, String otp);
}
