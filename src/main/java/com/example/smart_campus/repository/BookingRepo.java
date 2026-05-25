package com.example.smart_campus.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smart_campus.entity.Booking;

public interface BookingRepo extends JpaRepository<Booking, Integer> {
}