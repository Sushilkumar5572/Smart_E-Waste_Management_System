package com.infosys_springboot.e_waste.service;

import com.infosys_springboot.e_waste.dto.PickupRequestDto;
import com.infosys_springboot.e_waste.entity.PickupRequest;
import com.infosys_springboot.e_waste.entity.PickupStatus;
import com.infosys_springboot.e_waste.entity.User;
import com.infosys_springboot.e_waste.repository.PickupRequestRepository;
import com.infosys_springboot.e_waste.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PickupRequestServiceImpl implements PickupRequestService {

    private final PickupRequestRepository pickupRequestRepository;
    private final UserRepository userRepository;

    @Override
    public PickupRequest createRequest(PickupRequestDto dto, String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        PickupRequest request = PickupRequest.builder()
                .wasteType(dto.getWasteType())
                .quantity(dto.getQuantity())
                .address(dto.getAddress())
                .status(PickupStatus.PENDING)
                .user(user)
                .build();

        return pickupRequestRepository.save(request);
    }

    @Override
    public List<PickupRequest> getUserRequests(String userEmail) {
        return pickupRequestRepository.findByUserEmail(userEmail);
    }

    @Override
    public List<PickupRequest> getAllRequests() {
        return pickupRequestRepository.findAll();
    }

    @Override
    public List<PickupRequest> getRequestsByStatus(PickupStatus status) {
        return pickupRequestRepository.findByStatus(status);
    }

    @Override
    public PickupRequest assignPicker(Long requestId, Long pickerId) {

        PickupRequest request = pickupRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Pickup request not found"));

        User picker = userRepository.findById(pickerId)
                .orElseThrow(() -> new RuntimeException("Picker not found"));

        if (!picker.getRole().name().equals("PICKER")) {
            throw new RuntimeException("User is not a picker");
        }

        request.setPicker(picker);
        request.setStatus(PickupStatus.ASSIGNED);

        return pickupRequestRepository.save(request);
    }

    @Override
    public List<PickupRequest> getPickerRequests(String pickerEmail) {

        User picker = userRepository.findByEmail(pickerEmail)
                .orElseThrow(() -> new RuntimeException("Picker not found"));

        return pickupRequestRepository.findByPicker(picker);
    }

    @Override
    public PickupRequest updateStatus(Long requestId, PickupStatus status, String pickerEmail) {

        PickupRequest request = pickupRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Pickup request not found"));

        if (request.getPicker() == null ||
                !request.getPicker().getEmail().equals(pickerEmail)) {
            throw new RuntimeException("Unauthorized pickup access");
        }

        request.setStatus(status);
        return pickupRequestRepository.save(request);
    }


}
