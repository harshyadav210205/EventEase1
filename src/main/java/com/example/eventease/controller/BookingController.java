package com.example.eventease.controller;

import com.example.eventease.entity.Booking;
import com.example.eventease.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")

public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/book/{userId}/{eventId}")
    public Booking bookTicket(@PathVariable Long userId,
                              @PathVariable Long eventId,
                              @RequestParam int count) {
        return bookingService.bookTickets(userId, eventId, count);
    }
    @GetMapping("/")
    public String home() {
        return "✅ EventEase API is running successfully!";
    }
}
