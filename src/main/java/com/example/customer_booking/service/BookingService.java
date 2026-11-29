package com.example.customer_booking.service;

import com.example.customer_booking.dto.request.BookingRequestDTO;
import com.example.customer_booking.dto.response.BookingResponseDTO;
import com.example.customer_booking.entity.Booking;
import com.example.customer_booking.entity.Customer;
import com.example.customer_booking.mapper.BookingMapper;
import com.example.customer_booking.repository.BookingRepository;
import com.example.customer_booking.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookingService {
    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    CustomerRepository customerRepository;

    public BookingResponseDTO createBooking(BookingRequestDTO requestDTO) {
        // Check existing customer
        Long customerId = requestDTO.getCustomerId();
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(
                        () -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Customer not found with id: " + customerId
                        )
                );

        // Convert booking request dto -> booking entity
        Booking booking = BookingMapper.toEntity(requestDTO, customer);

        // set default new booking status = "Confirmed"
        booking.setBookingStatus("CONFIRMED");

        // Save new booking to db
        Booking savedBooking = bookingRepository.save(booking);

        // set new custom booking id
        String newCustomBookingCode = String.format("BK%04d",savedBooking.getId());
        savedBooking.setBookingCode(newCustomBookingCode);

        // Update the new custom booking code to the new created booking
        Booking updatedBooking = bookingRepository.save(savedBooking);

        // Convert booking entity -> booking response dto & return
        return BookingMapper.toResponseDTO(updatedBooking, false, true);

    }

    public List<BookingResponseDTO> getAllBookings() {

        List<Booking> bookings = bookingRepository.findAll();

        return bookings.stream()
                .map(booking -> BookingMapper.toResponseDTO(booking, false,false))
                .toList();
    }

    public BookingResponseDTO getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Booking not found with id: " + id
                )
        );

        return BookingMapper.toResponseDTO(booking, true, true);
    }
}
