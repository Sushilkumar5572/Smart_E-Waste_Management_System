package com.infosys_springboot.e_waste.service;

import com.infosys_springboot.e_waste.dto.LoginRequest;
import com.infosys_springboot.e_waste.dto.RegisterRequest;
import com.infosys_springboot.e_waste.entity.User;

public interface UserService {
    User register(RegisterRequest request);
    User login(LoginRequest request);
}
