package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Booking;

public interface BookingService {

    Booking saveBooking(Booking booking);

    List<Booking> getAllBookings();

    Booking getBookingById(Long id);
}
