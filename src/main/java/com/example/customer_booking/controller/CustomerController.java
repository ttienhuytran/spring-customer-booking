package com.example.customer_booking.controller;

import com.example.customer_booking.dto.request.CustomerProfileRequestDTO;
import com.example.customer_booking.dto.request.CustomerRequestDTO;
import com.example.customer_booking.dto.response.CustomerProfileUpdateResponseDTO;
import com.example.customer_booking.dto.response.CustomerResponseDTO;
import com.example.customer_booking.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // ==================== 1. CREATE CUSTOMER ====================

    @PostMapping
    public ResponseEntity<CustomerResponseDTO> createCustomer(@Valid @RequestBody CustomerRequestDTO requestDTO) {

        CustomerResponseDTO responseDTO = customerService.createCustomer(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    // ==================== 2. GET ALL CUSTOMERS ====================

    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers() {

        List<CustomerResponseDTO> customers = customerService.getAllCustomers();

        return ResponseEntity.ok(customers);
    }

    // ==================== 3. GET CUSTOMER BY ID ====================

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> getCustomerById(@PathVariable Long id) {

        CustomerResponseDTO responseDTO = customerService.getCustomerById(id);

        return ResponseEntity.ok(responseDTO);
    }

    // ==================== 4. UPDATE CUSTOMER PROFILE ====================

    @PutMapping("/{id}/profile")
    public ResponseEntity<CustomerProfileUpdateResponseDTO> updateCustomerProfile( @PathVariable Long id, @Valid @RequestBody CustomerProfileRequestDTO requestDTO) {

        CustomerProfileUpdateResponseDTO responseDTO =
                customerService.updateCustomerProfile(id, requestDTO);

        return ResponseEntity.ok(responseDTO);
    }
}