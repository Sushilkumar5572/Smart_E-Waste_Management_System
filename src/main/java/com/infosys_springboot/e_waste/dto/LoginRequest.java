package com.infosys_springboot.e_waste.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
