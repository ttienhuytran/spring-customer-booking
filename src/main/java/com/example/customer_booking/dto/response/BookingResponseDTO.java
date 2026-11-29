package com.example.customer_booking.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//"id": 1,
//"bookingCode": "BK0001",
//"movieName": "Avengers: Endgame",
//"showTime": "2026-12-01T19:30:00",
//"seatNumber": "A05",
//"totalPrice": 120000,
//"bookingStatus": "CONFIRMED",

public class BookingResponseDTO {
    private Long id;
    private String bookingCode;
    private String movieName;
    private LocalDateTime showTime;
    private String seatNumber;
    private BigDecimal totalPrice;
    private String bookingStatus;

    private BookingCustomerResponseDTO customer;

    // ==================== CONSTRUCTORS ====================
    public BookingResponseDTO() {
    }

    public BookingResponseDTO(Long id, String bookingCode, String movieName, LocalDateTime showTime, String seatNumber, BigDecimal totalPrice, String bookingStatus, BookingCustomerResponseDTO customer) {
        this.id = id;
        this.bookingCode = bookingCode;
        this.movieName = movieName;
        this.showTime = showTime;
        this.seatNumber = seatNumber;
        this.totalPrice = totalPrice;
        this.bookingStatus = bookingStatus;
        this.customer = customer;
    }

    // ==================== GETTERS AND SETTERS ====================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookingCode() {
        return bookingCode;
    }

    public void setBookingCode(String bookingCode) {
        this.bookingCode = bookingCode;
    }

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

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public BookingCustomerResponseDTO getCustomer() {
        return customer;
    }

    public void setCustomer(BookingCustomerResponseDTO customer) {
        this.customer = customer;
    }
}
