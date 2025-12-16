package com.infosys_springboot.e_waste.service;

import com.infosys_springboot.e_waste.dto.PickupRequestDto;
import com.infosys_springboot.e_waste.entity.PickupRequest;
import com.infosys_springboot.e_waste.entity.PickupStatus;

import java.util.List;

public interface PickupRequestService {

    PickupRequest createRequest(PickupRequestDto dto, String userEmail);

    List<PickupRequest> getUserRequests(String userEmail);

    List<PickupRequest> getAllRequests();

    List<PickupRequest> getRequestsByStatus(PickupStatus status);

    List<PickupRequest> getPickerRequests(String pickerEmail);

    PickupRequest assignPicker(Long requestId, Long pickerId);

    PickupRequest updateStatus(Long requestId, PickupStatus status, String pickerEmail);
}
