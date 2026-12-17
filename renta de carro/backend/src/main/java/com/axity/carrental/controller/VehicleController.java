package com.axity.carrental.controller;

import com.axity.carrental.dto.VehicleDTO;
import com.axity.carrental.entity.Category;
import com.axity.carrental.entity.Vehicle;
import com.axity.carrental.service.VehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAll() {
        return ResponseEntity.ok(vehicleService.findAll());
    }

    @GetMapping("/available")
    public ResponseEntity<List<Vehicle>> getAvailable() {
        return ResponseEntity.ok(vehicleService.findAvailable());
    }

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getCategories() {
        return ResponseEntity.ok(vehicleService.findAllCategories());
    }

    @PostMapping
    public ResponseEntity<Vehicle> create(@Valid @RequestBody VehicleDTO dto) {
        return ResponseEntity.ok(vehicleService.create(dto));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Vehicle> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(vehicleService.updateStatus(id, body.get("status")));
    }
}
