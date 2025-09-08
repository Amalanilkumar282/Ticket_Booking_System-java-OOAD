package com.ticketbooking.entity;

public class Ticket {
    private int id;
    private int bookingTicketId;
    private String seatNo;
    
    // Default constructor
    public Ticket() {}
    
    // Parameterized constructor
    public Ticket(int id, int bookingTicketId, String seatNo) {
        this.id = id;
        this.bookingTicketId = bookingTicketId;
        this.seatNo = seatNo;
    }
    
    // Constructor without id (for insertion)
    public Ticket(int bookingTicketId, String seatNo) {
        this.bookingTicketId = bookingTicketId;
        this.seatNo = seatNo;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getBookingTicketId() {
        return bookingTicketId;
    }
    
    public void setBookingTicketId(int bookingTicketId) {
        this.bookingTicketId = bookingTicketId;
    }
    
    public String getSeatNo() {
        return seatNo;
    }
    
    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }
    
    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", bookingTicketId=" + bookingTicketId +
                ", seatNo='" + seatNo + '\'' +
                '}';
    }
}
