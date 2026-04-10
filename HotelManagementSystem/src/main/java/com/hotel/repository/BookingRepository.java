package com.hotel.repository;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.reflect.TypeToken;
import com.hotel.model.Booking;

public class BookingRepository {

    private List<Booking> bookings = new ArrayList<>();
    private final String FILE_NAME = "src/main/data/bookings.json";

    public BookingRepository() {
        load();
    }

    public void load() {

        Type type = new TypeToken<List<Booking>>() {}.getType();
        List<Booking> data = FileHandler.load(FILE_NAME, type);

        if (data != null) {
            bookings = data;
        } else {
            bookings = new ArrayList<>();
        }
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        save();
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        save();
    }

    public void save() {
        FileHandler.save(bookings, FILE_NAME);
    }
}