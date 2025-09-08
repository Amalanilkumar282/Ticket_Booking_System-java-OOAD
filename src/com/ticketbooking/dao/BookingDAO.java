package com.ticketbooking.dao;

import com.ticketbooking.entity.Booking;
import java.util.List;

public interface BookingDAO {
    boolean insertBooking(Booking booking);
    Booking getBookingById(int id);
    List<Booking> getAllBookings();
    List<Booking> getBookingsByUserId(int userId);
    List<Booking> getBookingsByEventId(int eventId);
    boolean updateBooking(Booking booking);
    boolean deleteBooking(int id);
    boolean cancelBooking(int id);
}
