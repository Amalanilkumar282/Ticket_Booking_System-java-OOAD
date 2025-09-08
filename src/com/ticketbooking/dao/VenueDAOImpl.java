package com.ticketbooking.dao;

import com.ticketbooking.entity.Venue;
import com.ticketbooking.dbconnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VenueDAOImpl implements VenueDAO {
    
    @Override
    public boolean insertVenue(Venue venue) {
        String sql = "INSERT INTO venues (name, location, capacity) VALUES (?, ?, ?)";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setString(1, venue.getName());
            preparedStatement.setString(2, venue.getLocation());
            preparedStatement.setInt(3, venue.getCapacity());
            
            int rowsAffected = preparedStatement.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    venue.setId(generatedKeys.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    @Override
    public Venue getVenueById(int id) {
        String sql = "SELECT * FROM venues WHERE id = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                return extractVenueFromResultSet(resultSet);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public List<Venue> getAllVenues() {
        List<Venue> venues = new ArrayList<>();
        String sql = "SELECT * FROM venues ORDER BY name ASC";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            
            while (resultSet.next()) {
                venues.add(extractVenueFromResultSet(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return venues;
    }
    
    @Override
    public List<Venue> getVenuesByLocation(String location) {
        List<Venue> venues = new ArrayList<>();
        String sql = "SELECT * FROM venues WHERE location LIKE ? ORDER BY name ASC";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setString(1, "%" + location + "%");
            ResultSet resultSet = preparedStatement.executeQuery();
            
            while (resultSet.next()) {
                venues.add(extractVenueFromResultSet(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return venues;
    }
    
    @Override
    public boolean updateVenue(Venue venue) {
        String sql = "UPDATE venues SET name = ?, location = ?, capacity = ? WHERE id = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setString(1, venue.getName());
            preparedStatement.setString(2, venue.getLocation());
            preparedStatement.setInt(3, venue.getCapacity());
            preparedStatement.setInt(4, venue.getId());
            
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    @Override
    public boolean deleteVenue(int id) {
        String sql = "DELETE FROM venues WHERE id = ?";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, id);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private Venue extractVenueFromResultSet(ResultSet resultSet) throws SQLException {
        return new Venue(
            resultSet.getInt("id"),
            resultSet.getString("name"),
            resultSet.getString("location"),
            resultSet.getInt("capacity")
        );
    }
}
