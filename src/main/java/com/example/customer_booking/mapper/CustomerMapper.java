package com.example.customer_booking.mapper;

import com.example.customer_booking.dto.request.CustomerRequestDTO;
import com.example.customer_booking.dto.response.CustomerProfileResponseDTO;
import com.example.customer_booking.dto.response.CustomerProfileUpdateResponseDTO;
import com.example.customer_booking.dto.response.CustomerResponseDTO;
import com.example.customer_booking.entity.Customer;
import com.example.customer_booking.entity.CustomerProfile;

public class CustomerMapper {

    // ==================== REQUEST DTO -> ENTITY ====================
    public static Customer toEntity(CustomerRequestDTO requestDTO) {

        Customer customer = new Customer(
                requestDTO.getFullName(),
                requestDTO.getEmail(),
                requestDTO.getPhone()
        );

        // Check whether the request contains a profile.
        if (requestDTO.getProfile() != null) {

            CustomerProfile profile = new CustomerProfile(
                    requestDTO.getProfile().getDateOfBirth(),
                    requestDTO.getProfile().getGender(),
                    requestDTO.getProfile().getAddress()
            );

            // Establish the bidirectional relationship.
            customer.setCustomerProfile(profile);
            profile.setCustomer(customer);
        }

        return customer;
    }

    // ==================== ENTITY -> RESPONSE DTO ====================

    public static CustomerResponseDTO toResponseDTO(Customer customer) {

        CustomerProfileResponseDTO profileDTO = null;

        if (customer.getCustomerProfile() != null) {

            CustomerProfile profile = customer.getCustomerProfile();

            profileDTO = new CustomerProfileResponseDTO(
                    profile.getId(),
                    profile.getDateOfBirth(),
                    profile.getGender(),
                    profile.getAddress()
            );
        }

        return new CustomerResponseDTO(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone(),
                profileDTO
        );
    }



    // ==================== CUSTOMER PROFILE -> UPDATE RESPONSE DTO ====================

    public static CustomerProfileUpdateResponseDTO toProfileUpdateResponseDTO(
            CustomerProfile profile) {

        return new CustomerProfileUpdateResponseDTO(
                profile.getId(),
                profile.getDateOfBirth(),
                profile.getGender(),
                profile.getAddress(),
                profile.getCustomer().getId()
        );
    }

}