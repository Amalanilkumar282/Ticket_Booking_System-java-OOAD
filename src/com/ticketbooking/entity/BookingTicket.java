package com.ticketbooking.entity;

import java.math.BigDecimal;

public class BookingTicket {
    private int id;
    private int bookingId;
    private String ticketType; // VIP, General, Student, etc.
    private int quantity;
    private BigDecimal pricePerTicket;
    
    // Default constructor
    public BookingTicket() {}
    
    // Parameterized constructor
    public BookingTicket(int id, int bookingId, String ticketType, int quantity, BigDecimal pricePerTicket) {
        this.id = id;
        this.bookingId = bookingId;
        this.ticketType = ticketType;
        this.quantity = quantity;
        this.pricePerTicket = pricePerTicket;
    }
    
    // Constructor without id (for insertion)
    public BookingTicket(int bookingId, String ticketType, int quantity, BigDecimal pricePerTicket) {
        this.bookingId = bookingId;
        this.ticketType = ticketType;
        this.quantity = quantity;
        this.pricePerTicket = pricePerTicket;
    }
    
    // Method to calculate subtotal
    public BigDecimal getSubtotal() {
        return pricePerTicket.multiply(BigDecimal.valueOf(quantity));
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }
    
    public String getTicketType() {
        return ticketType;
    }
    
    public void setTicketType(String ticketType) {
        this.ticketType = ticketType;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public BigDecimal getPricePerTicket() {
        return pricePerTicket;
    }
    
    public void setPricePerTicket(BigDecimal pricePerTicket) {
        this.pricePerTicket = pricePerTicket;
    }
    
    @Override
    public String toString() {
        return "BookingTicket{" +
                "id=" + id +
                ", bookingId=" + bookingId +
                ", ticketType='" + ticketType + '\'' +
                ", quantity=" + quantity +
                ", pricePerTicket=" + pricePerTicket +
                ", subtotal=" + getSubtotal() +
                '}';
    }
}
