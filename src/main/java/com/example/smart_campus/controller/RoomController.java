package com.example.smart_campus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.smart_campus.entity.Room;
import com.example.smart_campus.service.RoomService;

@RestController
@RequestMapping("/api/room")
public class RoomController {

    @Autowired
    private RoomService service;

    @PostMapping("/save")
    public Room saveRoom(@RequestBody Room room) {

        return service.saveRoom(room);
    }

    @GetMapping("/all")
    public List<Room> getAllRooms() {

        return service.getAllRooms();
    }

    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable Integer id) {

        service.deleteRoom(id);

        return "Room Deleted";
    }
}