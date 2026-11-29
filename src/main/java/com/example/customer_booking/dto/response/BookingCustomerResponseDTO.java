package com.example.customer_booking.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

// "customer": {
//         "id": 1,
//         "fullName": "Nguyễn Văn An",
//         "phone": "0987654321"
//         }
public class BookingCustomerResponseDTO {
    private Long id;
    private String fullName;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String email;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String phone;

    public BookingCustomerResponseDTO() {
    }

    public BookingCustomerResponseDTO(Long id, String fullName, String email, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

