package com.axity.carrental.service;

import com.axity.carrental.dto.RentalRequest;
import com.axity.carrental.dto.ReturnRequest;
import com.axity.carrental.entity.*;
import com.axity.carrental.exception.BusinessException;
import com.axity.carrental.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalService {

    private final RentalRepository rentalRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final EmployeeRepository employeeRepository;

    public List<Rental> findAll() {
        return rentalRepository.findAll();
    }

    public List<Rental> findActive() {
        return rentalRepository.findByStatus("ACTIVA");
    }

    @Transactional
    public Rental createRental(RentalRequest request, String employeeNumber) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new BusinessException("Cliente no encontrado"));

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new BusinessException("Vehículo no encontrado"));

        if (!"DISPONIBLE".equals(vehicle.getStatus())) {
            throw new BusinessException("El vehículo no está disponible (Estado actual: " + vehicle.getStatus() + ")");
        }

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new BusinessException("La fecha de fin no puede ser anterior a la fecha de inicio");
        }

        Employee employee = employeeRepository.findByEmployeeNumber(employeeNumber)
                .orElseThrow(() -> new BusinessException("Empleado no encontrado"));

        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate());
        if (days <= 0) days = 1;

        BigDecimal totalAmount = vehicle.getDailyRate().multiply(BigDecimal.valueOf(days));

        vehicle.setStatus("RENTADO");
        vehicleRepository.save(vehicle);

        Rental rental = Rental.builder()
                .customer(customer)
                .vehicle(vehicle)
                .employee(employee)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .totalAmount(totalAmount)
                .status("ACTIVA")
                .build();

        return rentalRepository.save(rental);
    }

    @Transactional
    public Rental registerReturn(Long rentalId, ReturnRequest request) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new BusinessException("Operación de renta no encontrada"));

        if (!"ACTIVA".equals(rental.getStatus())) {
            throw new BusinessException("Esta renta ya fue finalizada previamente");
        }

        rental.setActualReturnDate(request.getActualReturnDate());
        rental.setStatus("FINALIZADA");
        rental.setReturnNotes(request.getReturnNotes());

        Vehicle vehicle = rental.getVehicle();
        if (Boolean.TRUE.equals(request.getHasMechanicalFailure())) {
            vehicle.setStatus("FALLA_MECANICA");
        } else {
            vehicle.setStatus("DISPONIBLE");
        }
        vehicleRepository.save(vehicle);

        return rentalRepository.save(rental);
    }
}
