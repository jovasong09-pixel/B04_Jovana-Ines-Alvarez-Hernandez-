package com.axity.carrental.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class LoginResponse {
    private String token;
    private String employeeNumber;
    private String fullName;
    private String role;
}
