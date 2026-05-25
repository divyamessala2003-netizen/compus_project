package com.example.smart_campus.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smart_campus.entity.Room;
import com.example.smart_campus.repository.RoomRepo;
import com.example.smart_campus.service.RoomService;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepo repo;

    @Override
    public Room saveRoom(Room room) {
        return repo.save(room);
    }

    @Override
    public List<Room> getAllRooms() {
        return repo.findAll();
    }

    @Override
    public Room getRoomById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Room Not Found"));
    }

    @Override
    public Room updateRoom(Integer id, Room room) {

        Room existing =
                repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Room Not Found"));

        existing.setRoomNumber(room.getRoomNumber());
        existing.setCapacity(room.getCapacity());
        existing.setBuilding(room.getBuilding());

        return repo.save(existing);
    }

    @Override
    public void deleteRoom(Integer id) {
        repo.deleteById(id);
    }
}