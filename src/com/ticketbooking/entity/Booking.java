package com.ticketbooking.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Booking {
    private int id;
    private int userId;
    private int eventId;
    private LocalDateTime bookingDate;
    private String status; // confirmed, cancelled
    private BigDecimal totalPrice;
    
    // Default constructor
    public Booking() {}
    
    // Parameterized constructor
    public Booking(int id, int userId, int eventId, LocalDateTime bookingDate, 
                   String status, BigDecimal totalPrice) {
        this.id = id;
        this.userId = userId;
        this.eventId = eventId;
        this.bookingDate = bookingDate;
        this.status = status;
        this.totalPrice = totalPrice;
    }
    
    // Constructor without id (for insertion)
    public Booking(int userId, int eventId, String status, BigDecimal totalPrice) {
        this.userId = userId;
        this.eventId = eventId;
        this.bookingDate = LocalDateTime.now();
        this.status = status;
        this.totalPrice = totalPrice;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public int getEventId() {
        return eventId;
    }
    
    public void setEventId(int eventId) {
        this.eventId = eventId;
    }
    
    public LocalDateTime getBookingDate() {
        return bookingDate;
    }
    
    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public BigDecimal getTotalPrice() {
        return totalPrice;
    }
    
    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }
    
    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", userId=" + userId +
                ", eventId=" + eventId +
                ", bookingDate=" + bookingDate +
                ", status='" + status + '\'' +
                ", totalPrice=" + totalPrice +
                '}';
    }
}
