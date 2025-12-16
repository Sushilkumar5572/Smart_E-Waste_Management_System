package com.infosys_springboot.e_waste.controller;

import com.infosys_springboot.e_waste.entity.PickupRequest;
import com.infosys_springboot.e_waste.entity.PickupStatus;
import com.infosys_springboot.e_waste.service.PickupRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/picker/pickups")
@RequiredArgsConstructor
public class PickerPickupController {

    private final PickupRequestService pickupRequestService;

    @GetMapping
    public ResponseEntity<List<PickupRequest>> getAssignedPickups() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                pickupRequestService.getPickerRequests(email)
        );
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<PickupRequest> acceptPickup(@PathVariable Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                pickupRequestService.updateStatus(id, PickupStatus.ACCEPTED, email)
        );
    }

    @PutMapping("/{id}/picked")
    public ResponseEntity<PickupRequest> markPicked(@PathVariable Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                pickupRequestService.updateStatus(id, PickupStatus.PICKED, email)
        );
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<PickupRequest> completePickup(@PathVariable Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                pickupRequestService.updateStatus(id, PickupStatus.COMPLETED, email)
        );
    }
}
