package com.hotel.ui;

import java.util.List;

import com.hotel.model.Room;
import com.hotel.service.RoomService;
import com.hotel.util.AppContext;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class RoomController {

    private RoomService roomService = new RoomService(AppContext.roomRepository);

    @FXML private TextField roomNumberField;
    @FXML private TextField priceField;
    @FXML private TextArea outputArea;

    @FXML private ComboBox<String> typeDropdown;

    @FXML
    public void initialize() {

        typeDropdown.getItems().addAll("STANDARD", "DELUXE", "SUITE");

        typeDropdown.setOnAction(e -> {

            String type = typeDropdown.getValue();

            if (type == null) return;

            switch (type) {
                case "STANDARD":
                    priceField.setText("500");
                    break;
                case "DELUXE":
                    priceField.setText("1000");
                    break;
                case "SUITE":
                    priceField.setText("1500");
                    break;
            }
        });
    }

    @FXML
    private void handleAddRoom() {
        try {

            int id = Integer.parseInt(roomNumberField.getText());
            String type = typeDropdown.getValue();
            double price = Double.parseDouble(priceField.getText());

            if (type == null) {
                outputArea.setText("Select room type");
                return;
            }

            String result = roomService.addRoom(id, type, price);

            outputArea.setText(result);

        } catch (Exception e) {
            outputArea.setText("Invalid input");
        }
    }

    @FXML
    private void handleViewRooms() {

        // 🔴 CRITICAL FIX: FORCE RELOAD FROM FILE
        AppContext.roomRepository.load();

        List<Room> rooms = roomService.getAllRooms();

        if (rooms.isEmpty()) {
            outputArea.setText("No rooms found");
            return;
        }

        StringBuilder result = new StringBuilder();

        for (Room r : rooms) {
            result.append("Room ID: ").append(r.getRoomId())
                  .append(" | Type: ").append(r.getType())
                  .append(" | Price: ").append(r.getPrice())
                  .append(" | Available: ").append(r.isAvailable())
                  .append("\n");
        }

        outputArea.setText(result.toString());
    }

    @FXML
    private void handleDeleteRoom() {
        try {

            int id = Integer.parseInt(roomNumberField.getText());

            AppContext.roomRepository.load();

            Room room = AppContext.roomRepository.findRoomById(id);

            if (room == null) {
                outputArea.setText("Room not found");
                return;
            }

            if (!room.isAvailable()) {
                outputArea.setText("Cannot delete: Room is occupied");
                return;
            }

            roomService.removeRoom(id);

            outputArea.setText("Room deleted");

        } catch (Exception e) {
            outputArea.setText("Invalid room ID");
        }
    }
}