package com.infosys_springboot.e_waste.dto;

import lombok.Data;

@Data
public class PickupRequestDto {
    private String wasteType;
    private int quantity;
    private String address;
}
