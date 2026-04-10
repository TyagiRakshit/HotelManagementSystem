package com.hotel.service;

import java.util.List;

import com.hotel.model.Room;
import com.hotel.repository.RoomRepository;

public class RoomService {

    private RoomRepository repository;

    public RoomService(RoomRepository repository) {
        this.repository = repository;
    }

    public String addRoom(int id, String type, double price) {

        if (repository.findRoomById(id) != null) {
            return "Room already exists with ID: " + id;
        }

        Room room = new Room(id, type, price);
        repository.addRoom(room);

        return "Room added successfully";
    }

    public List<Room> getAllRooms() {
        return repository.getAllRooms();
    }

    public Room getRoom(int id) {
        return repository.findRoomById(id);
    }

    public void removeRoom(int id) {
        Room room = repository.findRoomById(id);

        if (room != null) {
            repository.removeRoom(room);
        }
    }

    // ✅ NEW: only available rooms
    public List<Room> getAvailableRooms() {
        return repository.getAllRooms().stream()
                .filter(Room::isAvailable)
                .toList();
    }
}