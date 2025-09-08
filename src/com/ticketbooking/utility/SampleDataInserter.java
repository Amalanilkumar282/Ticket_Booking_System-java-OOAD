package com.ticketbooking.utility;

import com.ticketbooking.entity.*;
import com.ticketbooking.service.*;
import java.time.LocalDate;
import java.math.BigDecimal;

public class SampleDataInserter {
    
    public static void insertSampleBookings() {
        UserService userService = new UserServiceImpl();
        BookingService bookingService = new BookingServiceImpl();
        
        System.out.println("Inserting sample bookings for demonstration...");
        
        // Create some sample bookings
        Booking booking1 = new Booking(1, 1, "confirmed", new BigDecimal("150.00"));
        Booking booking2 = new Booking(2, 1, "confirmed", new BigDecimal("300.00"));
        Booking booking3 = new Booking(1, 2, "confirmed", new BigDecimal("99.99"));
        Booking booking4 = new Booking(5, 3, "cancelled", new BigDecimal("75.00"));
        Booking booking5 = new Booking(2, 4, "confirmed", new BigDecimal("250.00"));
        
        // Insert bookings
        bookingService.createBooking(booking1);
        bookingService.createBooking(booking2);
        bookingService.createBooking(booking3);
        bookingService.createBooking(booking4);
        bookingService.createBooking(booking5);
        
        System.out.println("Sample bookings inserted successfully!");
    }
    
    public static void main(String[] args) {
        insertSampleBookings();
        
        // Display the inserted data
        BookingService bookingService = new BookingServiceImpl();
        bookingService.displayAllBookingHistory();
    }
}
