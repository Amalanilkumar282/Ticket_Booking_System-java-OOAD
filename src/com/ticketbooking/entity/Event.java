package com.ticketbooking.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Event {
    private int id;
    private String name;
    private String description;
    private LocalDate eventDate;
    private int venueId;
    private int organizerId;
    private LocalDateTime createdAt;
    
    // Default constructor
    public Event() {}
    
    // Parameterized constructor
    public Event(int id, String name, String description, LocalDate eventDate, 
                 int venueId, int organizerId, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.eventDate = eventDate;
        this.venueId = venueId;
        this.organizerId = organizerId;
        this.createdAt = createdAt;
    }
    
    // Constructor without id (for insertion)
    public Event(String name, String description, LocalDate eventDate, 
                 int venueId, int organizerId) {
        this.name = name;
        this.description = description;
        this.eventDate = eventDate;
        this.venueId = venueId;
        this.organizerId = organizerId;
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDate getEventDate() {
        return eventDate;
    }
    
    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }
    
    public int getVenueId() {
        return venueId;
    }
    
    public void setVenueId(int venueId) {
        this.venueId = venueId;
    }
    
    public int getOrganizerId() {
        return organizerId;
    }
    
    public void setOrganizerId(int organizerId) {
        this.organizerId = organizerId;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", eventDate=" + eventDate +
                ", venueId=" + venueId +
                ", organizerId=" + organizerId +
                ", createdAt=" + createdAt +
                '}';
    }
}
