package com.axity.carrental.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class RentalRequest {
    @NotNull(message = "El cliente es obligatorio")
    private Long customerId;

    @NotNull(message = "El vehículo es obligatorio")
    private Long vehicleId;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate startDate;

    @NotNull(message = "La fecha de fin es obligatoria")
    private LocalDate endDate;
}
