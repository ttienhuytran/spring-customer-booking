package com.example.customer_booking.controller;

import com.example.customer_booking.dto.request.BookingRequestDTO;
import com.example.customer_booking.dto.response.BookingResponseDTO;
import com.example.customer_booking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // ==================== 1. CREATE NEW BOOKING WITH CUSTOMER ====================
    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(@Valid @RequestBody BookingRequestDTO requestDTO) {
        BookingResponseDTO responseDTO = bookingService.createBooking(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    // ==================== 2. GET ALL BOOKINGS ====================
    @GetMapping
    public ResponseEntity<List<BookingResponseDTO>> getAllBookings() {
        List<BookingResponseDTO> responseDTO = bookingService.getAllBookings();

        return ResponseEntity.ok(responseDTO);

    }

    // ==================== 3. GET BOOKING BY ID ====================

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponseDTO> getBookingById(@PathVariable Long id) {
        BookingResponseDTO bookingResponseDTO = bookingService.getBookingById(id);
        return ResponseEntity.ok(bookingResponseDTO);
    }
}
