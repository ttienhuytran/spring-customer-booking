package com.example.customer_booking.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    // ==================== PRIMARY KEY ====================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // ==================== BOOKING INFORMATION ====================

    @Column(name = "booking_code", unique = true, length = 50)
    private String bookingCode;

    @Column(name = "movie_name", nullable = false, length = 150)
    private String movieName;

    @Column(name = "show_time", nullable = false)
    private LocalDateTime showTime;

    @Column(name = "seat_number", nullable = false, length = 20)
    private String seatNumber;

    @Column(name = "total_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @Column(name = "booking_status", nullable = false, length = 30)
    private String bookingStatus;


    // ==================== MANY-TO-ONE RELATIONSHIP ====================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;


    // ==================== CONSTRUCTORS ====================

    public Booking() {
    }

    public Booking(String bookingCode, String movieName, LocalDateTime showTime, String seatNumber, BigDecimal totalPrice, String bookingStatus) {
        this.bookingCode = bookingCode;
        this.movieName = movieName;
        this.showTime = showTime;
        this.seatNumber = seatNumber;
        this.totalPrice = totalPrice;
        this.bookingStatus = bookingStatus;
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

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}