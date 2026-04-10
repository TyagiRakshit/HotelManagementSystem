package com.hotel.ui;

import java.util.List;

import com.hotel.model.Booking;
import com.hotel.model.Room;
import com.hotel.service.BookingService;
import com.hotel.service.RoomService;
import com.hotel.util.AppContext;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardController {

    private RoomService roomService = new RoomService(AppContext.roomRepository);
    private BookingService bookingService = new BookingService();

    @FXML private Label totalRoomsLabel;
    @FXML private Label totalGuestsLabel;
    @FXML private Label availableRoomsLabel;

    @FXML private StackPane contentArea;
    @FXML private VBox dashboardContent;

    @FXML
    public void initialize() {
        refreshStats();
    }

    private void refreshStats() {

        AppContext.roomRepository.load();
        AppContext.bookingRepository.load();

        List<Room> rooms = roomService.getAllRooms();
        List<Booking> bookings = bookingService.getAllBookings();

        totalRoomsLabel.setText(String.valueOf(rooms.size()));
        totalGuestsLabel.setText(String.valueOf(bookings.size()));
        availableRoomsLabel.setText(
                String.valueOf(rooms.stream().filter(Room::isAvailable).count()));
    }

    @FXML
    private void handleDashboard() {
        contentArea.getChildren().clear();
        dashboardContent.setVisible(true);
        refreshStats();
    }

    @FXML
    private void handleRooms() {
        dashboardContent.setVisible(false);
        load("/fxml/room.fxml");
    }

    @FXML
    private void handleBookings() {
        dashboardContent.setVisible(false);
        load("/fxml/booking_tabs.fxml");
    }

    private void load(String path) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
            Node view = loader.load();

            // 🔴 FIX HERE
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogout() {
        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/login.fxml"));

            Parent root = loader.load();

            Stage stage = (Stage) contentArea.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.centerOnScreen();
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}