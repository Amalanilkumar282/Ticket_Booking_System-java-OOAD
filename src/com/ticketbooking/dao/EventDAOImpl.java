package com.ticketbooking.dao;

import com.ticketbooking.entity.Event;
import com.ticketbooking.dbconnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class EventDAOImpl implements EventDAO {
    
    @Override
    public boolean insertEvent(Event event) {
        String sql = "INSERT INTO events (name, description, event_date, venue_id, organizer_id, created_at) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setString(1, event.getName());
            preparedStatement.setString(2, event.getDescription());
            preparedStatement.setDate(3, Date.valueOf(event.getEventDate()));
            preparedStatement.setInt(4, event.getVenueId());
            preparedStatement.setInt(5, event.getOrganizerId());
            preparedStatement.setTimestamp(6, Timestamp.valueOf(event.getCreatedAt()));
            
            int rowsAffected = preparedStatement.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    event.setId(generatedKeys.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    @Override
    public Event getEventById(int id) {
        String sql = "SELECT * FROM events WHERE id = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                return extractEventFromResultSet(resultSet);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events ORDER BY event_date ASC";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            
            while (resultSet.next()) {
                events.add(extractEventFromResultSet(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }
    
    @Override
    public List<Event> getEventsByVenueId(int venueId) {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events WHERE venue_id = ? ORDER BY event_date ASC";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, venueId);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            while (resultSet.next()) {
                events.add(extractEventFromResultSet(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }
    
    @Override
    public List<Event> getEventsByOrganizerId(int organizerId) {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events WHERE organizer_id = ? ORDER BY event_date ASC";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, organizerId);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            while (resultSet.next()) {
                events.add(extractEventFromResultSet(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }
    
    @Override
    public List<Event> getEventsByDate(LocalDate date) {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events WHERE event_date = ? ORDER BY created_at ASC";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setDate(1, Date.valueOf(date));
            ResultSet resultSet = preparedStatement.executeQuery();
            
            while (resultSet.next()) {
                events.add(extractEventFromResultSet(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }
    
    @Override
    public List<Event> getUpcomingEvents() {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events WHERE event_date >= CURDATE() ORDER BY event_date ASC";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            
            while (resultSet.next()) {
                events.add(extractEventFromResultSet(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }
    
    @Override
    public boolean updateEvent(Event event) {
        String sql = "UPDATE events SET name = ?, description = ?, event_date = ?, venue_id = ?, organizer_id = ? WHERE id = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setString(1, event.getName());
            preparedStatement.setString(2, event.getDescription());
            preparedStatement.setDate(3, Date.valueOf(event.getEventDate()));
            preparedStatement.setInt(4, event.getVenueId());
            preparedStatement.setInt(5, event.getOrganizerId());
            preparedStatement.setInt(6, event.getId());
            
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    @Override
    public boolean deleteEvent(int id) {
        String sql = "DELETE FROM events WHERE id = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, id);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private Event extractEventFromResultSet(ResultSet resultSet) throws SQLException {
        return new Event(
            resultSet.getInt("id"),
            resultSet.getString("name"),
            resultSet.getString("description"),
            resultSet.getDate("event_date").toLocalDate(),
            resultSet.getInt("venue_id"),
            resultSet.getInt("organizer_id"),
            resultSet.getTimestamp("created_at").toLocalDateTime()
        );
    }
}
