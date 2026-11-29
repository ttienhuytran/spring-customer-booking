package com.example.customer_booking.dto.response;

import java.time.LocalDate;

public class CustomerProfileResponseDTO {
    private Long id;
    private LocalDate dateOfBirth;
    private String gender;
    private String address;

    // ==================== CONSTRUCTORS ====================

    public CustomerProfileResponseDTO() {
    }

    public CustomerProfileResponseDTO(Long id, LocalDate dateOfBirth,
                                      String gender, String address) {
        this.id = id;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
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
}
