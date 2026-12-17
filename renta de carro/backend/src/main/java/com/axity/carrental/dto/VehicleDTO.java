package com.axity.carrental.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class VehicleDTO {
    private Long id;

    @NotNull(message = "La categoría es obligatoria")
    private Long categoryId;

    private String categoryName;

    @NotBlank(message = "La marca es obligatoria")
    private String brand;

    @NotBlank(message = "El modelo es obligatorio")
    private String model;

    @NotNull(message = "El año es obligatorio")
    @Min(1990)
    private Integer year;

    @NotBlank(message = "La placa es obligatoria")
    private String licensePlate;

    @NotNull(message = "La tarifa diaria es obligatoria")
    @Positive
    private BigDecimal dailyRate;

    private String features;
    private String status;
}
