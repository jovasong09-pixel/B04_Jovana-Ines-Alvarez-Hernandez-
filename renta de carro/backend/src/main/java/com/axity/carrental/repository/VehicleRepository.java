package com.axity.carrental.repository;

import com.axity.carrental.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByStatus(String status);
    List<Vehicle> findByCategoryIdAndStatus(Long categoryId, String status);
}
