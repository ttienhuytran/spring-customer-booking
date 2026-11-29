package com.example.customer_booking.repository;

import com.example.customer_booking.entity.Customer;
import com.example.customer_booking.entity.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerProfileRepository  extends JpaRepository<CustomerProfile, Long> {

}