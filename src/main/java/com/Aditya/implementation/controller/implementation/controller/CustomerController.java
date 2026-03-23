package com.Aditya.implementation.controller.implementation.controller;

import com.Aditya.implementation.controller.implementation.model.Booking;
import com.Aditya.implementation.controller.implementation.model.Turf;
import com.Aditya.implementation.controller.implementation.service.BookingService;
import com.Aditya.implementation.controller.implementation.service.TurfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private TurfService turfService;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        String username = auth.getName();
        List<Booking> bookings = bookingService.getBookingsByCustomer(username);
        long confirmed = bookings.stream().filter(b -> "CONFIRMED".equals(b.getStatus())).count();
        long cancelled = bookings.stream().filter(b -> "CANCELLED".equals(b.getStatus())).count();
        model.addAttribute("bookings", bookings);
        model.addAttribute("confirmedCount", confirmed);
        model.addAttribute("cancelledCount", cancelled);
        model.addAttribute("totalCount", bookings.size());
        model.addAttribute("username", username);
        return "customer/dashboard";
    }

    @GetMapping("/book-turf/{turfId}")
    public String bookTurfForm(@PathVariable Long turfId, Model model, Authentication auth) {
        Optional<Turf> turfOpt = turfService.getTurfById(turfId);
        if (turfOpt.isEmpty()) return "redirect:/turfs";

        Turf turf = turfOpt.get();
        LocalDate today = LocalDate.now();

        // Generate 7 upcoming dates
        List<LocalDate> dates = new java.util.ArrayList<>();
        for (int i = 0; i < 7; i++) {
            dates.add(today.plusDays(i));
        }

        // Get slot availability for today
        List<String> slots = bookingService.getAvailableSlots(turfId, today);

        model.addAttribute("turf", turf);
        model.addAttribute("dates", dates);
        model.addAttribute("selectedDate", today);
        model.addAttribute("slots", slots);
        model.addAttribute("username", auth.getName());
        return "customer/book-turf";
    }

    @GetMapping("/slots")
    @ResponseBody
    public List<String> getSlots(@RequestParam Long turfId, @RequestParam String date) {
        LocalDate localDate = LocalDate.parse(date);
        return bookingService.getAvailableSlots(turfId, localDate);
    }

    @PostMapping("/book-turf")
    public String confirmBooking(@RequestParam Long turfId,
                                  @RequestParam String bookingDate,
                                  @RequestParam String timeSlot,
                                  Authentication auth,
                                  Model model) {
        Optional<Turf> turfOpt = turfService.getTurfById(turfId);
        if (turfOpt.isEmpty()) return "redirect:/turfs";

        Turf turf = turfOpt.get();
        LocalDate date = LocalDate.parse(bookingDate);

        if (!bookingService.isSlotAvailable(turfId, date, timeSlot)) {
            model.addAttribute("error", "This slot is already booked. Please select another.");
            return "redirect:/customer/book-turf/" + turfId;
        }

        String username = auth.getName();
        String fullName = auth.getName(); // Use username as display name

        Booking booking = new Booking();
        booking.setTurfId(turfId);
        booking.setTurfName(turf.getName());
        booking.setTurfLocation(turf.getLocation());
        booking.setCustomerUsername(username);
        booking.setCustomerName(fullName);
        booking.setBookingDate(date);
        booking.setTimeSlot(timeSlot);
        booking.setTotalPrice(turf.getPricePerHour());
        booking.setStatus("CONFIRMED");

        bookingService.bookTurf(booking);
        return "redirect:/customer/my-bookings?success=true";
    }

    @GetMapping("/my-bookings")
    public String myBookings(Authentication auth, Model model) {
        List<Booking> bookings = bookingService.getBookingsByCustomer(auth.getName());
        model.addAttribute("bookings", bookings);
        return "customer/my-bookings";
    }

    @PostMapping("/cancel/{bookingId}")
    public String cancelBooking(@PathVariable Long bookingId, Authentication auth) {
        bookingService.cancelBooking(bookingId, auth.getName());
        return "redirect:/customer/my-bookings";
    }
}
