package com.axity.carrental;

import com.axity.carrental.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class CarRentalApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarRentalApplication.class, args);
    }

    @Bean
    CommandLineRunner ensureDefaultEmployeePassword(EmployeeRepository employeeRepository, PasswordEncoder encoder) {
        return args -> employeeRepository.findByEmployeeNumber("EMP-001").ifPresent(emp -> {
            if (!encoder.matches("cinnamoroll12", emp.getPassword())) {
                emp.setPassword(encoder.encode("cinnamoroll12"));
                employeeRepository.save(emp);
            }
        });
    }
}
