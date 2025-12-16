package com.infosys_springboot.e_waste.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pickup_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PickupRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String wasteType;

    private int quantity;

    private String address;

    @Enumerated(EnumType.STRING)
    private PickupStatus status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "picker_id")
    private User picker;
}
