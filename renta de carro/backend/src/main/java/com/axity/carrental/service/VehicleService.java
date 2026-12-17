package com.axity.carrental.service;

import com.axity.carrental.dto.VehicleDTO;
import com.axity.carrental.entity.Category;
import com.axity.carrental.entity.Vehicle;
import com.axity.carrental.exception.BusinessException;
import com.axity.carrental.repository.CategoryRepository;
import com.axity.carrental.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final CategoryRepository categoryRepository;

    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    public List<Vehicle> findAvailable() {
        return vehicleRepository.findByStatus("DISPONIBLE");
    }

    public List<Category> findAllCategories() {
        return categoryRepository.findAll();
    }

    public Vehicle create(VehicleDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new BusinessException("Categoría no encontrada"));

        Vehicle vehicle = Vehicle.builder()
                .category(category)
                .brand(dto.getBrand())
                .model(dto.getModel())
                .year(dto.getYear())
                .licensePlate(dto.getLicensePlate())
                .dailyRate(dto.getDailyRate())
                .features(dto.getFeatures())
                .status(dto.getStatus() != null ? dto.getStatus() : "DISPONIBLE")
                .build();
        return vehicleRepository.save(vehicle);
    }

    public Vehicle updateStatus(Long id, String status) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Vehículo no encontrado"));
        if (!List.of("DISPONIBLE", "RENTADO", "FALLA_MECANICA").contains(status)) {
            throw new BusinessException("Estado de vehículo inválido");
        }
        vehicle.setStatus(status);
        return vehicleRepository.save(vehicle);
    }
}
