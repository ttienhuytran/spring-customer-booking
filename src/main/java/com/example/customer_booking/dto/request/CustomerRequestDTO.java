package com.example.customer_booking.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CustomerRequestDTO {

    @NotBlank(message="Full name must not be blank")
    @Size(max=100, message = "Full name must not exceed 100 characters")
    private String fullName;

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Email must be valid")
    @Size(max=150, message = "Email must not exceed 150 characters")
    private String email;

    @NotBlank(message = "Phone must not be blank")
    @Pattern(
            regexp = "^(0[0-9]{9})$",
            message = "Phone must contain exactly 10 digits and start with 0"
    )
    private String phone;

    @Valid
    private CustomerProfileRequestDTO profile;

    // ==================== CONSTRUCTOR ====================

    public CustomerRequestDTO() {
    }

    public CustomerRequestDTO(String fullName, String email, String phone,
                              CustomerProfileRequestDTO profile) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.profile = profile;
    }

    // ==================== GETTERS AND SETTERS ====================

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public CustomerProfileRequestDTO getProfile() {
        return profile;
    }

    public void setProfile(CustomerProfileRequestDTO profile) {
        this.profile = profile;
    }
}