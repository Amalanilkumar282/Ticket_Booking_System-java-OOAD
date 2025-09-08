package com.ticketbooking.dao;

import com.ticketbooking.entity.Venue;
import java.util.List;

public interface VenueDAO {
    boolean insertVenue(Venue venue);
    Venue getVenueById(int id);
    List<Venue> getAllVenues();
    List<Venue> getVenuesByLocation(String location);
    boolean updateVenue(Venue venue);
    boolean deleteVenue(int id);
}
