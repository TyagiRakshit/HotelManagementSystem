package com.hotel.util;

import com.hotel.repository.BookingRepository;
import com.hotel.repository.RoomRepository;

public class AppContext {

    public static final RoomRepository roomRepository = new RoomRepository();
    public static final BookingRepository bookingRepository = new BookingRepository();
}