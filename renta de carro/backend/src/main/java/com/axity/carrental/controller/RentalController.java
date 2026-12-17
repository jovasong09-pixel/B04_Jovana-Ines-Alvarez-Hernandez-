package com.axity.carrental.controller;

import com.axity.carrental.dto.RentalRequest;
import com.axity.carrental.dto.ReturnRequest;
import com.axity.carrental.entity.Rental;
import com.axity.carrental.service.RentalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    @GetMapping
    public ResponseEntity<List<Rental>> getAll() {
        return ResponseEntity.ok(rentalService.findAll());
    }

    @GetMapping("/active")
    public ResponseEntity<List<Rental>> getActive() {
        return ResponseEntity.ok(rentalService.findActive());
    }

    @PostMapping
    public ResponseEntity<Rental> create(@Valid @RequestBody RentalRequest request, Authentication auth) {
        return ResponseEntity.ok(rentalService.createRental(request, auth.getName()));
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<Rental> returnVehicle(@PathVariable Long id, @Valid @RequestBody ReturnRequest request) {
        return ResponseEntity.ok(rentalService.registerReturn(id, request));
    }
}
