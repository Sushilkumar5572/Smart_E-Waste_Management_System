package com.infosys_springboot.e_waste.service;

import com.infosys_springboot.e_waste.config.OtpUtil;
import com.infosys_springboot.e_waste.entity.OtpVerification;
import com.infosys_springboot.e_waste.repository.OtpVerificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private final OtpVerificationRepository otpRepository;
    private final OtpUtil otpUtil;
    private final EmailService emailService;

    @Override
    public void sendOtp(String email) {

        otpRepository.findByEmail(email)
                .forEach(otpRepository::delete);

        String otp = otpUtil.generateOtp();

        OtpVerification otpVerification = OtpVerification.builder()
                .email(email)
                .otp(otp)
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .verified(false)
                .build();

        otpRepository.save(otpVerification);
        emailService.sendOtp(email, otp);
    }


    @Override
    public boolean verifyOtp(String email, String otp) {

        OtpVerification otpVerification = otpRepository
                .findByEmailAndOtp(email, otp)
                .orElseThrow(() -> new RuntimeException("Invalid OTP"));

        if (otpVerification.isVerified()) {
            throw new RuntimeException("OTP already used");
        }

        if (otpVerification.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        otpVerification.setVerified(true);
        otpRepository.save(otpVerification);

        return true;
    }

}
