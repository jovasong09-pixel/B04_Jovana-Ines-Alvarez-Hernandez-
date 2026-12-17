package com.axity.carrental.service;

import com.axity.carrental.dto.LoginRequest;
import com.axity.carrental.dto.LoginResponse;
import com.axity.carrental.entity.Employee;
import com.axity.carrental.exception.BusinessException;
import com.axity.carrental.repository.EmployeeRepository;
import com.axity.carrental.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {
        Employee emp = employeeRepository.findByEmployeeNumber(request.getEmployeeNumber())
                .orElseThrow(() -> new BusinessException("Credenciales inválidas"));

        if (!passwordEncoder.matches(request.getPassword(), emp.getPassword())) {
            throw new BusinessException("Credenciales inválidas");
        }

        String token = jwtUtil.generateToken(emp.getEmployeeNumber(), emp.getRole());
        return new LoginResponse(token, emp.getEmployeeNumber(), emp.getFullName(), emp.getRole());
    }
}
