package com.example.smart_campus.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smart_campus.entity.Room;

public interface RoomRepo extends JpaRepository<Room, Integer> {
}