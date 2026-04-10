package com.hotel.ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class BookingDashboardController {

    @FXML private StackPane contentArea;

    private void loadView(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/" + fxml));

            Node view = loader.load();

            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleCreateBooking() {
        loadView("create_booking.fxml");
    }

    @FXML
    private void handleAvailableRooms() {
        loadView("available_rooms.fxml");
    }

    @FXML
    private void handleViewBookings() {
        loadView("view_bookings.fxml");
    }

    @FXML
    private void handleCheckout() {
        loadView("checkout.fxml");
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/dashboard.fxml"));

            Scene scene = new Scene(loader.load(), 900, 600);

            Stage stage = (Stage) contentArea.getScene().getWindow();
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}