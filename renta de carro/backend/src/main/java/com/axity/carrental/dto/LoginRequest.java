package com.axity.carrental.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank(message = "El número de empleado es obligatorio")
    private String employeeNumber;

    @NotBlank(message = "La contraseña es obligatoria")
    private String password;
}
