package com.example.customer_booking.dto.response;

import java.time.LocalDate;

public class CustomerProfileUpdateResponseDTO {
    private Long id;
    private LocalDate dateOfBirth;
    private String gender;
    private String address;
    private Long customerId;

    // ==================== CONSTRUCTORS ====================

    public CustomerProfileUpdateResponseDTO() {
    }

    public CustomerProfileUpdateResponseDTO(
            Long id,
            LocalDate dateOfBirth,
            String gender,
            String address,
            Long customerId) {

        this.id = id;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
        this.customerId = customerId;
    }

    // ==================== GETTERS AND SETTERS ====================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}
