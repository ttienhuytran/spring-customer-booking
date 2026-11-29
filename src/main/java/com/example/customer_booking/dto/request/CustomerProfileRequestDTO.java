package com.example.customer_booking.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class CustomerProfileRequestDTO {

    @PastOrPresent(message = "Date of birth must not be in the future")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Gender must not be blank")
    @Pattern(
            regexp = "MALE|FEMALE|OTHER",
            message = "Gender must be MALE, FEMALE or OTHER"
    )
    private String gender;

    @NotBlank(message = "Address must not be blank")
    @Size(max = 255, message = "Address must not exceed 255 characters")
    private String address;

    // ==================== CONSTRUCTORS ====================

    public CustomerProfileRequestDTO() {
    }

    public CustomerProfileRequestDTO(LocalDate dateOfBirth,
                                     String gender,
                                     String address) {
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
    }

    // ==================== GETTERS AND SETTERS ====================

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