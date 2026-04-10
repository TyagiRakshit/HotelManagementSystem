package com.hotel.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking implements Serializable {

    private int bookingId;

    // 🔴 FIX: store only ID
    private int roomId;

    private Customer customer;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Booking(int bookingId, int roomId, Customer customer,
                   LocalDate checkIn, LocalDate checkOut) {

        this.bookingId = bookingId;
        this.roomId = roomId;
        this.customer = customer;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public long getTotalDays() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    public int getRoomId() {
        return roomId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getBookingId() {
        return bookingId;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId +
                ", Room ID: " + roomId +
                ", Customer: " + customer.getName() +
                ", Days: " + getTotalDays();
    }
}