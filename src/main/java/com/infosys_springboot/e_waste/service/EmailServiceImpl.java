package com.infosys_springboot.e_waste.service;

import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Override
    public void sendOtp(String email, String otp) {
        System.out.println("OTP sent to " + email + " : " + otp);
    }
}
