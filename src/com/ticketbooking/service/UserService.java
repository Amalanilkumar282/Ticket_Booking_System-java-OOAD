package com.ticketbooking.service;

import com.ticketbooking.entity.User;
import java.util.List;

public interface UserService {
    boolean registerUser(User user);
    User getUserById(int id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    List<User> getUsersByRole(String role);
    boolean updateUser(User user);
    boolean deleteUser(int id);
    void displayAllUsers();
    void displayUsersByRole(String role);
    void insertUserFromInput();
}
