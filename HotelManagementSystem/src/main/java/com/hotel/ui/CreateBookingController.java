package com.hotel.ui;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import com.hotel.model.Customer;
import com.hotel.model.Room;
import com.hotel.service.BookingService;
import com.hotel.service.RoomService;
import com.hotel.util.AppContext;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class CreateBookingController {

    private BookingService bookingService = new BookingService();
    private RoomService roomService = new RoomService(AppContext.roomRepository);

    @FXML private ComboBox<Room> roomCombo;
    @FXML private Label typeLabel;
    @FXML private Label priceLabel;

    @FXML private TextField nameField;
    @FXML private TextField phoneField;

    @FXML private DatePicker checkInDate;
    @FXML private DatePicker checkOutDate;

    @FXML private TextArea outputArea;

    @FXML
    public void initialize() {

        AppContext.roomRepository.load();

        List<Room> rooms = roomService.getAvailableRooms();
        roomCombo.getItems().addAll(rooms);

        roomCombo.setOnAction(e -> {
            Room r = roomCombo.getValue();
            if (r != null) {
                typeLabel.setText(r.getType());
                priceLabel.setText(String.valueOf(r.getPrice()));
            }
        });
    }

    @FXML
    private void handleCreateBooking() {

        try {

            Room room = roomCombo.getValue();

            String name = nameField.getText();
            String phone = phoneField.getText();

            LocalDate in = checkInDate.getValue();
            LocalDate out = checkOutDate.getValue();

            Customer customer = new Customer(0, name, phone);

            String result = bookingService.createBooking(
                    room != null ? room.getRoomId() : -1,
                    customer, in, out);

            // 🔴 CORE FIX
            if (result.startsWith("ERROR")) {
                outputArea.setText(result);
                return;
            }

            // ✔ ONLY IF SUCCESS → SHOW BILL
            long days = ChronoUnit.DAYS.between(in, out);
            double total = days * room.getPrice();

            outputArea.setText(
                    result +
                    "\n--- BILL ---" +
                    "\nCustomer: " + name +
                    "\nRoom Type: " + room.getType() +
                    "\nPrice/day: " + room.getPrice() +
                    "\nDays: " + days +
                    "\nTOTAL: " + total
            );

        } catch (Exception e) {
            outputArea.setText("ERROR: Something went wrong");
        }
    }
}