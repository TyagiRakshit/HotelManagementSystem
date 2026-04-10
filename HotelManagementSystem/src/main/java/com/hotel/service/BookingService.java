package com.hotel.service;

import java.time.LocalDate;
import java.util.List;

import com.hotel.model.Booking;
import com.hotel.model.Customer;
import com.hotel.model.Room;
import com.hotel.repository.BookingRepository;
import com.hotel.repository.RoomRepository;
import com.hotel.util.AppContext;

public class BookingService {

    private BookingRepository bookingRepo = AppContext.bookingRepository;
    private RoomRepository roomRepo = AppContext.roomRepository;

    // =========================
    // 🔴 VALIDATION METHODS
    // =========================

    private String validateCustomer(Customer customer) {

        if (customer == null) return "ERROR: Customer data missing";

        String name = customer.getName();
        String phone = customer.getPhone();

        if (name == null || name.trim().isEmpty()) {
            return "ERROR: Customer name cannot be empty";
        }

        if (phone == null || !phone.matches("\\d{10}")) {
            return "ERROR: Phone number must be exactly 10 digits";
        }

        return null; // valid
    }

    private String validateDates(LocalDate in, LocalDate out) {

        if (in == null || out == null) {
            return "ERROR: Dates must be selected";
        }

        if (!out.isAfter(in)) {
            return "ERROR: Check-out must be after check-in";
        }

        if (in.isBefore(LocalDate.now())) {
            return "ERROR: Check-in cannot be in the past";
        }

        return null;
    }

    private String validateRoom(Room room) {

        if (room == null) {
            return "ERROR: Room not found";
        }

        if (!room.isAvailable()) {
            return "ERROR: Room is already booked";
        }

        return null;
    }

    // =========================
    // 🔴 ID GENERATION
    // =========================

    private int generateId() {
        bookingRepo.load();

        int max = 0;

        for (Booking b : bookingRepo.getAllBookings()) {
            if (b.getBookingId() > max) {
                max = b.getBookingId();
            }
        }

        return max + 1;
    }

    // =========================
    // 🔴 CREATE BOOKING
    // =========================

    public String createBooking(int roomId, Customer customer,
                                LocalDate in, LocalDate out) {

        bookingRepo.load();
        roomRepo.load();

        // 🔴 VALIDATE CUSTOMER
        String customerError = validateCustomer(customer);
        if (customerError != null) return customerError;

        // 🔴 VALIDATE DATES
        String dateError = validateDates(in, out);
        if (dateError != null) return dateError;

        // 🔴 VALIDATE ROOM
        Room room = roomRepo.findRoomById(roomId);
        String roomError = validateRoom(room);
        if (roomError != null) return roomError;

        // 🔴 BOOK ROOM
        room.bookRoom();
        roomRepo.save();

        int id = generateId();

        Booking booking = new Booking(id, roomId, customer, in, out);

        bookingRepo.addBooking(booking);

        return "SUCCESS: Booking created (ID: " + id + ")";
    }

    // =========================
    // 🔴 GET BOOKINGS
    // =========================

    public List<Booking> getAllBookings() {
        bookingRepo.load();
        return bookingRepo.getAllBookings();
    }

    // =========================
    // 🔴 CHECKOUT
    // =========================

    public String checkout(int bookingId) {

        bookingRepo.load();
        roomRepo.load();

        List<Booking> bookings = bookingRepo.getAllBookings();

        for (Booking b : bookings) {

            if (b.getBookingId() == bookingId) {

                Room room = roomRepo.findRoomById(b.getRoomId());

                if (room != null) {
                    room.checkoutRoom();
                    roomRepo.save();
                }

                bookingRepo.removeBooking(b);

                return "SUCCESS: Checkout completed (Booking ID: " + bookingId + ")";
            }
        }

        return "ERROR: Booking not found";
    }
}