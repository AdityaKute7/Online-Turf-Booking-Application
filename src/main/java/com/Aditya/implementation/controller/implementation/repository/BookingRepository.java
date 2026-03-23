package com.Aditya.implementation.controller.implementation.repository;

import com.Aditya.implementation.controller.implementation.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByCustomerUsername(String customerUsername);
    List<Booking> findByTurfId(Long turfId);
    Optional<Booking> findByTurfIdAndBookingDateAndTimeSlotAndStatus(
            Long turfId, LocalDate bookingDate, String timeSlot, String status);
}
