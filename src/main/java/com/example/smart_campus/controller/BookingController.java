package com.example.smart_campus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.smart_campus.entity.Booking;
import com.example.smart_campus.service.BookingService;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping("/save")
    public Booking saveBooking(
            @RequestBody Booking booking) {

        return service.saveBooking(booking);
    }

    @GetMapping("/all")
    public List<Booking> getAllBookings() {

        return service.getAllBookings();
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(
            @PathVariable Integer id) {

        service.deleteBooking(id);

        return "Booking Deleted";
    }
}