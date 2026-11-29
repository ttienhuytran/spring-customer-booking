package com.example.customer_booking.service;

import com.example.customer_booking.dto.request.CustomerProfileRequestDTO;
import com.example.customer_booking.dto.request.CustomerRequestDTO;
import com.example.customer_booking.dto.response.CustomerProfileUpdateResponseDTO;
import com.example.customer_booking.dto.response.CustomerResponseDTO;
import com.example.customer_booking.entity.Customer;
import com.example.customer_booking.entity.CustomerProfile;
import com.example.customer_booking.mapper.CustomerMapper;
import com.example.customer_booking.repository.CustomerProfileRepository;
import com.example.customer_booking.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerProfileRepository customerProfileRepository;

    public CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO) {

        // Convert Request DTO into Customer Entity.
        Customer customer = CustomerMapper.toEntity(requestDTO);

        // Save Customer and its associated Profile to DB
        Customer savedCustomer = customerRepository.save(customer);

        // Convert saved Entity into Response DTO.
        return CustomerMapper.toResponseDTO(savedCustomer);
    }

    public List<CustomerResponseDTO> getAllCustomers() {

        List<Customer> customers = customerRepository.findAll();

        return customers.stream()
                .map(CustomerMapper::toResponseDTO)
                .toList();
    }


    public CustomerResponseDTO getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found with id: " + id
                )
        );

        return CustomerMapper.toResponseDTO(customer);
    }

    public CustomerProfileUpdateResponseDTO updateCustomerProfile(Long customerId, CustomerProfileRequestDTO requestDTO) {

        // Step 1: Find Customer by ID.
        Customer customer = customerRepository.findById(customerId).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found with id: " + customerId
                )
        );

        // Step 2: Get CustomerProfile.
        CustomerProfile profile = customer.getCustomerProfile();

        // Step 3: Check whether Customer has a Profile.
        if (profile == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer profile not found for customer id: " + customerId
            );
        }

        // Step 4: Update Profile information.
        profile.setDateOfBirth(requestDTO.getDateOfBirth());
        profile.setGender(requestDTO.getGender());
        profile.setAddress(requestDTO.getAddress());

        // Step 5: Save updated Profile.
        CustomerProfile updatedProfile = customerProfileRepository.save(profile);

        // Step 6: Convert Entity to Update Response DTO.
        return CustomerMapper.toProfileUpdateResponseDTO(updatedProfile);
    }

}
