package com.ticketbooking.service;

import com.ticketbooking.entity.Booking;
import com.ticketbooking.entity.User;
import com.ticketbooking.entity.Event;
import java.util.List;

public interface BookingService {
    boolean createBooking(Booking booking);
    Booking getBookingById(int id);
    List<Booking> getAllBookings();
    List<Booking> getBookingHistoryByUserId(int userId);
    List<Booking> getBookingsByEventId(int eventId);
    boolean updateBooking(Booking booking);
    boolean cancelBooking(int id);
    void displayBookingHistory(int userId);
    void displayAllBookingHistory();
    void displayBookingDetails(int bookingId);
}
