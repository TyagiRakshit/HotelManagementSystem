package com.hotel.ui;

import java.util.List;

import com.hotel.model.Booking;
import com.hotel.model.Room;
import com.hotel.service.BookingService;
import com.hotel.util.AppContext;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ViewBookingController {

    private BookingService bookingService = new BookingService();

    @FXML private TextArea outputArea;
    @FXML private TextField bookingIdField;

    @FXML
public void initialize() {
    loadBookings();
}

private void loadBookings() {

    // 🔴 FIX
    AppContext.bookingRepository.load();

    List<Booking> bookings = bookingService.getAllBookings();

    if (bookings.isEmpty()) {
        outputArea.setText("No bookings");
        return;
    }

    StringBuilder sb = new StringBuilder();

    for (Booking b : bookings) {

        Room room = AppContext.roomRepository.findRoomById(b.getRoomId());

        double price = room.getPrice();
        long days = b.getTotalDays();
        double total = price * days;

        sb.append("ID: ").append(b.getBookingId())
          .append(" | Room: ").append(b.getRoomId())
          .append(" | ").append(room.getType())
          .append(" | ").append(b.getCustomer().getName())
          .append(" | Days: ").append(days)
          .append(" | Total: ").append(total)
          .append("\n");
       }

    outputArea.setText(sb.toString());
   }

    @FXML
    private void handleCheckout() {

        try {
            int id = Integer.parseInt(bookingIdField.getText());

            String result = bookingService.checkout(id);

            loadBookings();
            outputArea.appendText("\n" + result);

        } catch (Exception e) {
            outputArea.setText("Invalid ID");
        }
    }
}