package com.example.eventease.service;

import com.example.eventease.entity.*;
import com.example.eventease.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private EventRepository eventRepo;

    @Autowired
    private UserRepository userRepo;

    public Booking bookTickets(Long userId, Long eventId, int count) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Event event = eventRepo.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found"));

        if (event.getAvailableSeats() < count) {
            throw new RuntimeException("Not enough seats available!");
        }

        event.setAvailableSeats(event.getAvailableSeats() - count);
        eventRepo.save(event);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setEvent(event);
        booking.setNumberOfTickets(count);
        booking.setBookingDate(LocalDateTime.now());
        return bookingRepo.save(booking);
    }
}
