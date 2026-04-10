package com.hotel.model;

public class Bill {

    private Booking booking;

    public Bill(Booking booking) {
        this.booking = booking;
    }

    // Core logic
    public double calculateTotal() {
        long days = booking.getTotalDays();
        double pricePerDay = booking.getRoom().getPrice();
        return days * pricePerDay;
    }

    // Display bill
    public void printBill() {
        System.out.println("----- BILL -----");
        System.out.println("Customer: " + booking.getCustomer().getName());
        System.out.println("Room ID: " + booking.getRoom().getRoomId());
        System.out.println("Days Stayed: " + booking.getTotalDays());
        System.out.println("Price per Day: " + booking.getRoom().getPrice());
        System.out.println("Total Amount: " + calculateTotal());
    }
}