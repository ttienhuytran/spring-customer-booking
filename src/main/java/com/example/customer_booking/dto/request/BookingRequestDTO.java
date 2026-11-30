package com.example.customer_booking.dto.request;

//{
//        "movieName": "Avengers: Endgame",
//        "showTime": "2026-12-01T19:30:00",
//        "seatNumber": "A05",
//        "totalPrice": 120000,
//        "customerId": 1
//}

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingRequestDTO {

    @NotBlank
    @Size(max=150)
    private String movieName;

    @NotNull
    private LocalDateTime showTime;

    @NotBlank
    @Size(max = 20)
    private String seatNumber;

    @NotNull
    @Positive
    @Digits(integer = 10, fraction = 2)
    private BigDecimal totalPrice;

    @NotNull
    @Positive
    private Long customerId;

    // ==================== CONSTRUCTOR ====================
    public BookingRequestDTO() {
    }

    public BookingRequestDTO(String movieName, LocalDateTime showTime, String seatNumber, BigDecimal totalPrice, Long customerId) {
        this.movieName = movieName;
        this.showTime = showTime;
        this.seatNumber = seatNumber;
        this.totalPrice = totalPrice;
        this.customerId = customerId;
    }

    // ==================== GETTERS AND SETTERS ====================
    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public LocalDateTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalDateTime showTime) {
        this.showTime = showTime;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}
