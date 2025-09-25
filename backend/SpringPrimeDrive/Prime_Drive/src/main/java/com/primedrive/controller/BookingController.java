package com.primedrive.controller;

import com.primedrive.bean.Booking;
import com.primedrive.repo.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000") 
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;
    
    @PostMapping("/add")
   
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Additional endpoints (e.g., create, update, delete) can be added here
}
