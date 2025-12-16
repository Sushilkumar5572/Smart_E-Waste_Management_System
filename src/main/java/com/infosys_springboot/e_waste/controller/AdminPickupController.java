package com.infosys_springboot.e_waste.controller;

import com.infosys_springboot.e_waste.dto.AssignPickerRequest;
import com.infosys_springboot.e_waste.entity.PickupRequest;
import com.infosys_springboot.e_waste.entity.PickupStatus;
import com.infosys_springboot.e_waste.service.PickupRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/pickups")
@RequiredArgsConstructor
public class AdminPickupController {

    private final PickupRequestService pickupRequestService;

    @GetMapping
    public ResponseEntity<List<PickupRequest>> getAllRequests() {
        return ResponseEntity.ok(pickupRequestService.getAllRequests());
    }

    @GetMapping("/pending")
    public ResponseEntity<List<PickupRequest>> getPendingRequests() {
        return ResponseEntity.ok(
                pickupRequestService.getRequestsByStatus(PickupStatus.PENDING)
        );
    }

    @PostMapping("/assign")
    public ResponseEntity<PickupRequest> assignPicker(
            @RequestBody AssignPickerRequest request) {

        return ResponseEntity.ok(
                pickupRequestService.assignPicker(
                        request.getPickupRequestId(),
                        request.getPickerId()
                )
        );
    }
}
