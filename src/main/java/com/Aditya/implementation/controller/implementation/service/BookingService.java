package com.Aditya.implementation.controller.implementation.service;

import com.Aditya.implementation.controller.implementation.model.Booking;
import com.Aditya.implementation.controller.implementation.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    private static final String[] ALL_SLOTS = {
        "06:00 AM", "07:00 AM", "08:00 AM", "09:00 AM",
        "10:00 AM", "11:00 AM", "12:00 PM", "01:00 PM",
        "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM",
        "06:00 PM", "07:00 PM", "08:00 PM", "09:00 PM"
    };

    public Booking bookTurf(Booking booking) {
        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByCustomer(String customerUsername) {
        return bookingRepository.findByCustomerUsername(customerUsername);
    }

    public List<Booking> getBookingsByTurfId(Long turfId) {
        return bookingRepository.findByTurfId(turfId);
    }

    public boolean cancelBooking(Long bookingId, String customerUsername) {
        Optional<Booking> opt = bookingRepository.findById(bookingId);
        if (opt.isPresent() && opt.get().getCustomerUsername().equals(customerUsername)) {
            Booking booking = opt.get();
            booking.setStatus("CANCELLED");
            bookingRepository.save(booking);
            return true;
        }
        return false;
    }

    public boolean isSlotAvailable(Long turfId, LocalDate date, String slot) {
        Optional<Booking> existing = bookingRepository
                .findByTurfIdAndBookingDateAndTimeSlotAndStatus(turfId, date, slot, "CONFIRMED");
        return existing.isEmpty();
    }

    public List<String> getAvailableSlots(Long turfId, LocalDate date) {
        List<Booking> bookedSlots = bookingRepository.findByTurfId(turfId)
                .stream()
                .filter(b -> b.getBookingDate().equals(date) && "CONFIRMED".equals(b.getStatus()))
                .toList();

        List<String> booked = bookedSlots.stream().map(Booking::getTimeSlot).toList();
        List<String> available = new ArrayList<>();
        for (String slot : ALL_SLOTS) {
            available.add(booked.contains(slot) ? "BOOKED:" + slot : "AVAILABLE:" + slot);
        }
        return available;
    }

    public String[] getAllSlots() {
        return ALL_SLOTS;
    }
}
