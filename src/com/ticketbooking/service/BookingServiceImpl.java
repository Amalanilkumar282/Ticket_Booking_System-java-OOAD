package com.ticketbooking.service;

import com.ticketbooking.entity.Booking;
import com.ticketbooking.entity.User;
import com.ticketbooking.entity.Event;
import com.ticketbooking.dao.BookingDAO;
import com.ticketbooking.dao.BookingDAOImpl;
import com.ticketbooking.dao.UserDAO;
import com.ticketbooking.dao.UserDAOImpl;
import com.ticketbooking.dao.EventDAO;
import com.ticketbooking.dao.EventDAOImpl;
import java.util.List;
import java.time.format.DateTimeFormatter;

public class BookingServiceImpl implements BookingService {
    
    private BookingDAO bookingDAO;
    private UserDAO userDAO;
    private EventDAO eventDAO;
    
    public BookingServiceImpl() {
        this.bookingDAO = new BookingDAOImpl();
        this.userDAO = new UserDAOImpl();
        this.eventDAO = new EventDAOImpl();
    }
    
    @Override
    public boolean createBooking(Booking booking) {
        try {
            return bookingDAO.insertBooking(booking);
        } catch (Exception e) {
            System.err.println("Error creating booking: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public Booking getBookingById(int id) {
        try {
            return bookingDAO.getBookingById(id);
        } catch (Exception e) {
            System.err.println("Error retrieving booking: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public List<Booking> getAllBookings() {
        try {
            return bookingDAO.getAllBookings();
        } catch (Exception e) {
            System.err.println("Error retrieving all bookings: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public List<Booking> getBookingHistoryByUserId(int userId) {
        try {
            return bookingDAO.getBookingsByUserId(userId);
        } catch (Exception e) {
            System.err.println("Error retrieving booking history for user: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public List<Booking> getBookingsByEventId(int eventId) {
        try {
            return bookingDAO.getBookingsByEventId(eventId);
        } catch (Exception e) {
            System.err.println("Error retrieving bookings for event: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public boolean updateBooking(Booking booking) {
        try {
            return bookingDAO.updateBooking(booking);
        } catch (Exception e) {
            System.err.println("Error updating booking: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean cancelBooking(int id) {
        try {
            return bookingDAO.cancelBooking(id);
        } catch (Exception e) {
            System.err.println("Error cancelling booking: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public void displayBookingHistory(int userId) {
        System.out.println("\n===== BOOKING HISTORY FOR USER ID: " + userId + " =====");
        
        User user = userDAO.getUserById(userId);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }
        
        System.out.println("User: " + user.getName() + " (" + user.getEmail() + ")");
        System.out.println("Role: " + user.getRole());
        
        List<Booking> bookings = getBookingHistoryByUserId(userId);
        
        if (bookings == null || bookings.isEmpty()) {
            System.out.println("No booking history found for this user.");
            return;
        }
        
        System.out.println("\nTotal Bookings: " + bookings.size());
        System.out.println("=".repeat(100));
        System.out.printf("%-8s %-10s %-30s %-20s %-12s %-15s%n", 
                         "Book ID", "Event ID", "Event Name", "Booking Date", "Status", "Total Price");
        System.out.println("=".repeat(100));
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        for (Booking booking : bookings) {
            Event event = eventDAO.getEventById(booking.getEventId());
            String eventName = (event != null) ? event.getName() : "Unknown Event";
            
            System.out.printf("%-8d %-10d %-30s %-20s %-12s $%-14.2f%n",
                booking.getId(),
                booking.getEventId(),
                eventName.length() > 28 ? eventName.substring(0, 25) + "..." : eventName,
                booking.getBookingDate().format(formatter),
                booking.getStatus().toUpperCase(),
                booking.getTotalPrice()
            );
        }
        System.out.println("=".repeat(100));
    }
    
    @Override
    public void displayAllBookingHistory() {
        System.out.println("\n===== ALL BOOKING HISTORY =====");
        
        List<Booking> bookings = getAllBookings();
        
        if (bookings == null || bookings.isEmpty()) {
            System.out.println("No bookings found in the system.");
            return;
        }
        
        System.out.println("Total Bookings in System: " + bookings.size());
        System.out.println("=".repeat(120));
        System.out.printf("%-8s %-10s %-20s %-30s %-20s %-12s %-15s%n", 
                         "Book ID", "User ID", "User Name", "Event Name", "Booking Date", "Status", "Total Price");
        System.out.println("=".repeat(120));
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        for (Booking booking : bookings) {
            User user = userDAO.getUserById(booking.getUserId());
            Event event = eventDAO.getEventById(booking.getEventId());
            
            String userName = (user != null) ? user.getName() : "Unknown User";
            String eventName = (event != null) ? event.getName() : "Unknown Event";
            
            System.out.printf("%-8d %-10d %-20s %-30s %-20s %-12s $%-14.2f%n",
                booking.getId(),
                booking.getUserId(),
                userName.length() > 18 ? userName.substring(0, 15) + "..." : userName,
                eventName.length() > 28 ? eventName.substring(0, 25) + "..." : eventName,
                booking.getBookingDate().format(formatter),
                booking.getStatus().toUpperCase(),
                booking.getTotalPrice()
            );
        }
        System.out.println("=".repeat(120));
    }
    
    @Override
    public void displayBookingDetails(int bookingId) {
        System.out.println("\n===== BOOKING DETAILS =====");
        
        Booking booking = getBookingById(bookingId);
        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }
        
        User user = userDAO.getUserById(booking.getUserId());
        Event event = eventDAO.getEventById(booking.getEventId());
        
        System.out.println("Booking ID: " + booking.getId());
        System.out.println("Booking Date: " + booking.getBookingDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("Status: " + booking.getStatus().toUpperCase());
        System.out.println("Total Price: $" + booking.getTotalPrice());
        
        System.out.println("\nCustomer Details:");
        if (user != null) {
            System.out.println("  Name: " + user.getName());
            System.out.println("  Email: " + user.getEmail());
            System.out.println("  Phone: " + user.getPhone());
            System.out.println("  Role: " + user.getRole());
        } else {
            System.out.println("  User information not available");
        }
        
        System.out.println("\nEvent Details:");
        if (event != null) {
            System.out.println("  Event Name: " + event.getName());
            System.out.println("  Description: " + event.getDescription());
            System.out.println("  Event Date: " + event.getEventDate());
        } else {
            System.out.println("  Event information not available");
        }
        
        System.out.println("=".repeat(50));
    }
}
