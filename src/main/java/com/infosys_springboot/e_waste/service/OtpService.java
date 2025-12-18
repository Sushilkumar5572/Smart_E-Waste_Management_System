package com.infosys_springboot.e_waste.service;

public interface OtpService {

    void sendOtp(String email);

    boolean verifyOtp(String email, String otp);
}
