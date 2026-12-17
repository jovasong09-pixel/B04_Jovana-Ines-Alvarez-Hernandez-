package com.axity.carrental.service;

import com.axity.carrental.dto.RentalRequest;
import com.axity.carrental.dto.ReturnRequest;
import com.axity.carrental.entity.*;
import com.axity.carrental.exception.BusinessException;
import com.axity.carrental.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RentalServiceTest {

    @Mock private RentalRepository rentalRepository;
    @Mock private CustomerRepository customerRepository;
    @Mock private VehicleRepository vehicleRepository;
    @Mock private EmployeeRepository employeeRepository;

    @InjectMocks private RentalService rentalService;

    @Test
    void createRental_Success() {
        Customer customer = Customer.builder().id(1L).fullName("Laura").build();
        Vehicle vehicle = Vehicle.builder().id(1L).dailyRate(BigDecimal.valueOf(750)).status("DISPONIBLE").build();
        Employee emp = Employee.builder().id(1L).employeeNumber("EMP-001").build();

        RentalRequest req = new RentalRequest();
        req.setCustomerId(1L);
        req.setVehicleId(1L);
        req.setStartDate(LocalDate.of(2026, 12, 18));
        req.setEndDate(LocalDate.of(2026, 12, 20));

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));
        when(employeeRepository.findByEmployeeNumber("EMP-001")).thenReturn(Optional.of(emp));
        when(rentalRepository.save(any(Rental.class))).thenAnswer(i -> i.getArguments()[0]);

        Rental result = rentalService.createRental(req, "EMP-001");

        assertEquals(BigDecimal.valueOf(1500), result.getTotalAmount());
        assertEquals("RENTADO", vehicle.getStatus());
        assertEquals("ACTIVA", result.getStatus());
    }

    @Test
    void createRental_ThrowsExceptionWhenVehicleNotAvailable() {
        Customer customer = Customer.builder().id(1L).build();
        Vehicle vehicle = Vehicle.builder().id(1L).status("FALLA_MECANICA").build();

        RentalRequest req = new RentalRequest();
        req.setCustomerId(1L);
        req.setVehicleId(1L);
        req.setStartDate(LocalDate.now());
        req.setEndDate(LocalDate.now().plusDays(1));

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));

        assertThrows(BusinessException.class, () -> rentalService.createRental(req, "EMP-001"));
    }

    @Test
    void registerReturn_WithMechanicalFailureSetsStatusProperly() {
        Vehicle vehicle = Vehicle.builder().id(1L).status("RENTADO").build();
        Rental rental = Rental.builder().id(10L).vehicle(vehicle).status("ACTIVA").build();

        ReturnRequest req = new ReturnRequest();
        req.setActualReturnDate(LocalDate.now());
        req.setHasMechanicalFailure(true);
        req.setReturnNotes("Falla en frenos");

        when(rentalRepository.findById(10L)).thenReturn(Optional.of(rental));
        when(rentalRepository.save(any(Rental.class))).thenAnswer(i -> i.getArguments()[0]);

        Rental updated = rentalService.registerReturn(10L, req);

        assertEquals("FINALIZADA", updated.getStatus());
        assertEquals("FALLA_MECANICA", vehicle.getStatus());
    }
}
