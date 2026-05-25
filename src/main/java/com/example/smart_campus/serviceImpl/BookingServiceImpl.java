package com.example.smart_campus.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smart_campus.entity.Booking;
import com.example.smart_campus.repository.BookingRepo;
import com.example.smart_campus.service.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepo repo;

    @Override
    public Booking saveBooking(Booking booking) {
        booking.setStatus("PENDING");
        return repo.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return repo.findAll();
    }

    @Override
    public Booking getBookingById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking Not Found"));
    }

    @Override
    public Booking updateBooking(Integer id,
                                 Booking booking) {

        Booking existing =
                repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking Not Found"));

        existing.setBookingDate(
                booking.getBookingDate());

        existing.setTimeSlot(
                booking.getTimeSlot());

        existing.setStatus(
                booking.getStatus());

        return repo.save(existing);
    }

    @Override
    public void deleteBooking(Integer id) {
        repo.deleteById(id);
    }
}