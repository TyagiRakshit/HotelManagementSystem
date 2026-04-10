package com.hotel.repository;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.reflect.TypeToken;
import com.hotel.model.Room;

public class RoomRepository {

    private List<Room> rooms;
    private final String FILE_NAME = "src/main/data/rooms.json";

    public RoomRepository() {
        load();
    }

    public void load() {
        Type type = new TypeToken<List<Room>>() {}.getType();
        List<Room> data = FileHandler.load(FILE_NAME, type);

        rooms = (data != null) ? data : new ArrayList<>();
    }

    public void addRoom(Room room) {
        rooms.add(room);
        save();
    }

    public List<Room> getAllRooms() {
        return rooms;
    }

    public Room findRoomById(int roomId) {
        return rooms.stream()
                .filter(r -> r.getRoomId() == roomId)
                .findFirst()
                .orElse(null);
    }

    public void removeRoom(Room room) {
        rooms.remove(room);
        save();
    }

    public void save() {
        FileHandler.save(rooms, FILE_NAME);
    }
}