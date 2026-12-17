package com.axity.carrental.service;

import com.axity.carrental.dto.CustomerDTO;
import com.axity.carrental.entity.Customer;
import com.axity.carrental.exception.BusinessException;
import com.axity.carrental.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer create(CustomerDTO dto) {
        Customer customer = Customer.builder()
                .fullName(dto.getFullName())
                .address(dto.getAddress())
                .birthDate(dto.getBirthDate())
                .phone(dto.getPhone())
                .build();
        return customerRepository.save(customer);
    }

    public Customer update(Long id, CustomerDTO dto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Cliente no encontrado"));
        customer.setFullName(dto.getFullName());
        customer.setAddress(dto.getAddress());
        customer.setBirthDate(dto.getBirthDate());
        customer.setPhone(dto.getPhone());
        return customerRepository.save(customer);
    }
}
