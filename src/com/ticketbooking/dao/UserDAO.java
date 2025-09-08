package com.ticketbooking.dao;

import com.ticketbooking.entity.User;
import java.util.List;

public interface UserDAO {
    boolean insertUser(User user);
    User getUserById(int id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    List<User> getUsersByRole(String role);
    boolean updateUser(User user);
    boolean deleteUser(int id);
}
