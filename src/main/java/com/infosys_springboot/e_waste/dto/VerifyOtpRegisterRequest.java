package com.infosys_springboot.e_waste.dto;

import com.infosys_springboot.e_waste.entity.Role;
import lombok.Data;

@Data
public class VerifyOtpRegisterRequest {

    private String name;
    private String email;
    private String password;
    private Role role;
    private String otp;
}
