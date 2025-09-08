package com.ticketbooking.dao;

import com.ticketbooking.entity.Event;
import java.util.List;
import java.time.LocalDate;

public interface EventDAO {
    boolean insertEvent(Event event);
    Event getEventById(int id);
    List<Event> getAllEvents();
    List<Event> getEventsByVenueId(int venueId);
    List<Event> getEventsByOrganizerId(int organizerId);
    List<Event> getEventsByDate(LocalDate date);
    List<Event> getUpcomingEvents();
    boolean updateEvent(Event event);
    boolean deleteEvent(int id);
}
