package com.infosys_springboot.e_waste.dto;

import lombok.Data;

@Data
public class AssignPickerRequest {
    private Long pickupRequestId;
    private Long pickerId;
}
