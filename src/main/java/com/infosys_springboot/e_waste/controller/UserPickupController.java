package com.infosys_springboot.e_waste.controller;

import com.infosys_springboot.e_waste.dto.PickupRequestDto;
import com.infosys_springboot.e_waste.entity.PickupRequest;
import com.infosys_springboot.e_waste.service.PickupRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/pickups")
@RequiredArgsConstructor
public class UserPickupController {

    private final PickupRequestService pickupRequestService;

    @PostMapping
    public ResponseEntity<PickupRequest> createPickup(@RequestBody PickupRequestDto dto) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                pickupRequestService.createRequest(dto, email)
        );
    }

    @GetMapping
    public ResponseEntity<List<PickupRequest>> getMyPickups() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                pickupRequestService.getUserRequests(email)
        );
    }
}
