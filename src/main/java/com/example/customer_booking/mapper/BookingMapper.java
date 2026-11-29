package com.example.customer_booking.mapper;

import com.example.customer_booking.dto.request.BookingRequestDTO;
import com.example.customer_booking.dto.response.BookingCustomerResponseDTO;
import com.example.customer_booking.dto.response.BookingResponseDTO;
import com.example.customer_booking.entity.Booking;
import com.example.customer_booking.entity.Customer;

public class BookingMapper {
    // ==================== BOOKING REQUEST DTO -> BOOKING ENTITY ====================
    public static Booking toEntity(BookingRequestDTO bookingRequestDTO, Customer customer) {
        Booking newBooking = new Booking();
        newBooking.setMovieName(bookingRequestDTO.getMovieName());
        newBooking.setShowTime(bookingRequestDTO.getShowTime());
        newBooking.setSeatNumber(bookingRequestDTO.getSeatNumber());
        newBooking.setTotalPrice(bookingRequestDTO.getTotalPrice());
        newBooking.setCustomer(customer);
        customer.getBookings().add(newBooking);

        return newBooking;
    }

    // ==================== BOOKING ENTITY -> BOOKING RESPONSE DTO ====================
    public static BookingResponseDTO toResponseDTO(Booking booking, boolean includeCustomerEmail, boolean includeCustomerPhone) {
        BookingResponseDTO bookingResponseDTO = new BookingResponseDTO();
        Customer customer = booking.getCustomer();

        BookingCustomerResponseDTO bookingCustomerResponseDTO = new BookingCustomerResponseDTO();
        bookingCustomerResponseDTO.setId(customer.getId());
        bookingCustomerResponseDTO.setFullName(customer.getFullName());
        bookingCustomerResponseDTO.setEmail(includeCustomerEmail ? customer.getEmail(): null);
        bookingCustomerResponseDTO.setPhone(includeCustomerPhone ? customer.getPhone() : null);

        bookingResponseDTO.setId(booking.getId());
        bookingResponseDTO.setBookingCode(booking.getBookingCode());
        bookingResponseDTO.setMovieName(booking.getMovieName());
        bookingResponseDTO.setShowTime(booking.getShowTime());
        bookingResponseDTO.setSeatNumber(booking.getSeatNumber());
        bookingResponseDTO.setTotalPrice(booking.getTotalPrice());
        bookingResponseDTO.setBookingStatus(booking.getBookingStatus());
        bookingResponseDTO.setCustomer(bookingCustomerResponseDTO);

        return bookingResponseDTO;
    }



}
