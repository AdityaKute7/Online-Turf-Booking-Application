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
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/owner")
public class OwnerController {

    @Autowired
    private TurfService turfService;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        String username = auth.getName();
        List<Turf> myTurfs = turfService.getTurfsByOwner(username);
        long totalBookings = myTurfs.stream()
                .mapToLong(t -> bookingService.getBookingsByTurfId(t.getId()).size())
                .sum();
        double totalRevenue = myTurfs.stream()
                .flatMap(t -> bookingService.getBookingsByTurfId(t.getId()).stream())
                .filter(b -> "CONFIRMED".equals(b.getStatus()))
                .mapToDouble(b -> b.getTotalPrice() != null ? b.getTotalPrice() : 0)
                .sum();

        model.addAttribute("myTurfs", myTurfs);
        model.addAttribute("turfCount", myTurfs.size());
        model.addAttribute("totalBookings", totalBookings);
        model.addAttribute("totalRevenue", totalRevenue);
        model.addAttribute("username", username);
        return "owner/dashboard";
    }

    @GetMapping("/add-turf")
    public String addTurfForm() {
        return "owner/add-turf";
    }

    @PostMapping("/add-turf")
    public String addTurf(@RequestParam String name,
                           @RequestParam String location,
                           @RequestParam String sport,
                           @RequestParam Double pricePerHour,
                           @RequestParam String description,
                           @RequestParam(required = false) MultipartFile image,
                           Authentication auth) throws IOException {
        Turf turf = new Turf();
        turf.setName(name);
        turf.setLocation(location);
        turf.setSport(sport);
        turf.setPricePerHour(pricePerHour);
        turf.setDescription(description);
        turf.setOwnerUsername(auth.getName());
        // Get display name from principal
        turf.setOwnerName(auth.getName());

        turfService.saveTurf(turf, image);
        return "redirect:/owner/my-turfs?added=true";
    }

    @GetMapping("/my-turfs")
    public String myTurfs(Authentication auth, Model model) {
        List<Turf> turfs = turfService.getTurfsByOwner(auth.getName());
        model.addAttribute("turfs", turfs);
        return "owner/my-turfs";
    }

    @PostMapping("/delete-turf/{id}")
    public String deleteTurf(@PathVariable Long id, Authentication auth) {
        turfService.getTurfById(id).ifPresent(turf -> {
            if (turf.getOwnerUsername().equals(auth.getName())) {
                turfService.deleteTurf(id);
            }
        });
        return "redirect:/owner/my-turfs";
    }

    @GetMapping("/bookings")
    public String viewBookings(Authentication auth, Model model) {
        List<Turf> myTurfs = turfService.getTurfsByOwner(auth.getName());
        List<Booking> allBookings = myTurfs.stream()
                .flatMap(t -> bookingService.getBookingsByTurfId(t.getId()).stream())
                .toList();
        model.addAttribute("bookings", allBookings);
        model.addAttribute("turfCount", myTurfs.size());
        return "owner/bookings";
    }
}
