package com.example.customer_booking.dto.response;

public class CustomerResponseDTO {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private CustomerProfileResponseDTO profile;

    // ==================== CONSTRUCTORS ====================

    public CustomerResponseDTO() {
    }

    public CustomerResponseDTO(Long id, String fullName, String email,
                               String phone, CustomerProfileResponseDTO profile) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.profile = profile;
    }

    // ==================== GETTERS AND SETTERS ====================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public CustomerProfileResponseDTO getProfile() {
        return profile;
    }

    public void setProfile(CustomerProfileResponseDTO profile) {
        this.profile = profile;
    }
}