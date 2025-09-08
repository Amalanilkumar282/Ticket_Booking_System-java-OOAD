package com.ticketbooking.service;

import com.ticketbooking.entity.User;
import com.ticketbooking.dao.UserDAO;
import com.ticketbooking.dao.UserDAOImpl;
import java.util.List;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class UserServiceImpl implements UserService {
    
    private UserDAO userDAO;
    private Scanner scanner;
    
    public UserServiceImpl() {
        this.userDAO = new UserDAOImpl();
        this.scanner = new Scanner(System.in);
    }
    
    @Override
    public boolean registerUser(User user) {
        try {
            // Check if email already exists
            if (userDAO.getUserByEmail(user.getEmail()) != null) {
                System.out.println("Error: Email already exists!");
                return false;
            }
            
            return userDAO.insertUser(user);
        } catch (Exception e) {
            System.err.println("Error registering user: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public User getUserById(int id) {
        try {
            return userDAO.getUserById(id);
        } catch (Exception e) {
            System.err.println("Error retrieving user: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public User getUserByEmail(String email) {
        try {
            return userDAO.getUserByEmail(email);
        } catch (Exception e) {
            System.err.println("Error retrieving user by email: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public List<User> getAllUsers() {
        try {
            return userDAO.getAllUsers();
        } catch (Exception e) {
            System.err.println("Error retrieving all users: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public List<User> getUsersByRole(String role) {
        try {
            return userDAO.getUsersByRole(role);
        } catch (Exception e) {
            System.err.println("Error retrieving users by role: " + e.getMessage());
            return null;
        }
    }
    
    @Override
    public boolean updateUser(User user) {
        try {
            return userDAO.updateUser(user);
        } catch (Exception e) {
            System.err.println("Error updating user: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean deleteUser(int id) {
        try {
            return userDAO.deleteUser(id);
        } catch (Exception e) {
            System.err.println("Error deleting user: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public void displayAllUsers() {
        System.out.println("\n===== ALL USERS =====");
        
        List<User> users = getAllUsers();
        
        if (users == null || users.isEmpty()) {
            System.out.println("No users found in the system.");
            return;
        }
        
        System.out.println("Total Users: " + users.size());
        System.out.println("=".repeat(100));
        System.out.printf("%-5s %-20s %-30s %-15s %-12s %-20s%n", 
                         "ID", "Name", "Email", "Phone", "Role", "Created At");
        System.out.println("=".repeat(100));
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        for (User user : users) {
            System.out.printf("%-5d %-20s %-30s %-15s %-12s %-20s%n",
                user.getId(),
                user.getName().length() > 18 ? user.getName().substring(0, 15) + "..." : user.getName(),
                user.getEmail().length() > 28 ? user.getEmail().substring(0, 25) + "..." : user.getEmail(),
                user.getPhone(),
                user.getRole().toUpperCase(),
                user.getCreatedAt().format(formatter)
            );
        }
        System.out.println("=".repeat(100));
    }
    
    @Override
    public void displayUsersByRole(String role) {
        System.out.println("\n===== USERS WITH ROLE: " + role.toUpperCase() + " =====");
        
        List<User> users = getUsersByRole(role);
        
        if (users == null || users.isEmpty()) {
            System.out.println("No users found with role: " + role);
            return;
        }
        
        System.out.println("Total Users with role '" + role + "': " + users.size());
        System.out.println("=".repeat(100));
        System.out.printf("%-5s %-20s %-30s %-15s %-20s%n", 
                         "ID", "Name", "Email", "Phone", "Created At");
        System.out.println("=".repeat(100));
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        for (User user : users) {
            System.out.printf("%-5d %-20s %-30s %-15s %-20s%n",
                user.getId(),
                user.getName().length() > 18 ? user.getName().substring(0, 15) + "..." : user.getName(),
                user.getEmail().length() > 28 ? user.getEmail().substring(0, 25) + "..." : user.getEmail(),
                user.getPhone(),
                user.getCreatedAt().format(formatter)
            );
        }
        System.out.println("=".repeat(100));
    }
    
    @Override
    public void insertUserFromInput() {
        System.out.println("\n===== REGISTER NEW USER =====");
        
        try {
            System.out.print("Enter user name: ");
            String name = scanner.nextLine().trim();
            
            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();
            
            // Validate email format (basic validation)
            if (!email.contains("@") || !email.contains(".")) {
                System.out.println("Invalid email format!");
                return;
            }
            
            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine().trim();
            
            System.out.println("Select role:");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Organizer");
            System.out.print("Enter choice (1-3): ");
            
            int roleChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            String role;
            switch (roleChoice) {
                case 1:
                    role = "customer";
                    break;
                case 2:
                    role = "admin";
                    break;
                case 3:
                    role = "organizer";
                    break;
                default:
                    System.out.println("Invalid choice! Defaulting to customer role.");
                    role = "customer";
            }
            
            User user = new User(name, email, phone, role);
            
            if (registerUser(user)) {
                System.out.println("User registered successfully!");
                System.out.println("User ID: " + user.getId());
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Role: " + user.getRole());
            } else {
                System.out.println("Failed to register user!");
            }
            
        } catch (Exception e) {
            System.out.println("Error during user registration: " + e.getMessage());
            scanner.nextLine(); // clear invalid input
        }
    }
}
