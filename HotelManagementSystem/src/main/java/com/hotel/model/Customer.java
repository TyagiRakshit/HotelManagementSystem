package com.hotel.model;

import java.io.Serializable;

public class Customer implements Serializable {

    private int customerId;
    private String name;
    private String phone;

    public Customer(int customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return "Customer ID: " + customerId +
               ", Name: " + name +
               ", Phone: " + phone;
    }
}