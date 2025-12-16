package com.infosys_springboot.e_waste.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.infosys_springboot.e_waste.entity.*;

import java.util.List;

public interface PickupRequestRepository extends JpaRepository<PickupRequest, Long> {

    List<PickupRequest> findByUserEmail(String email);

    List<PickupRequest> findByStatus(String status);

    List<PickupRequest> findByStatus(PickupStatus status);

    List<PickupRequest> findByPicker(User picker);
}
