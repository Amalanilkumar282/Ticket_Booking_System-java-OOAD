package com.ticketbooking.utility;

import java.util.Scanner;
import com.ticketbooking.service.BookingService;
import com.ticketbooking.service.BookingServiceImpl;
import com.ticketbooking.service.UserService;
import com.ticketbooking.service.UserServiceImpl;

public class TicketBookingUtility {

    public static void main(String[] args) {
        
        BookingService bookingService = new BookingServiceImpl();
        UserService userService = new UserServiceImpl();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("         TICKET BOOKING SYSTEM MENU");
            System.out.println("=".repeat(60));
            System.out.println("1. View All Users");
            System.out.println("2. Register New User");
            System.out.println("3. View Users by Role");
            System.out.println("4. View All Booking History");
            System.out.println("5. View User Specific Booking History");
            System.out.println("6. View Booking Details");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Exit");
            System.out.println("=".repeat(60));
            System.out.print("Enter your choice (1-8): ");
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        userService.displayAllUsers();
                        break;
                        
                    case 2:
                        userService.insertUserFromInput();
                        break;
                        
                    case 3:
                        System.out.println("\nSelect role to view:");
                        System.out.println("1. Customers");
                        System.out.println("2. Admins");
                        System.out.println("3. Organizers");
                        System.out.print("Enter choice (1-3): ");
                        
                        int roleChoice = scanner.nextInt();
                        scanner.nextLine();
                        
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
                                System.out.println("Invalid choice!");
                                continue;
                        }
                        userService.displayUsersByRole(role);
                        break;
                        
                    case 4:
                        bookingService.displayAllBookingHistory();
                        break;
                        
                    case 5:
                        System.out.print("Enter User ID to view booking history: ");
                        int userId = scanner.nextInt();
                        scanner.nextLine();
                        bookingService.displayBookingHistory(userId);
                        break;
                        
                    case 6:
                        System.out.print("Enter Booking ID to view details: ");
                        int bookingId = scanner.nextInt();
                        scanner.nextLine();
                        bookingService.displayBookingDetails(bookingId);
                        break;
                        
                    case 7:
                        System.out.print("Enter Booking ID to cancel: ");
                        int cancelBookingId = scanner.nextInt();
                        scanner.nextLine();
                        
                        if (bookingService.cancelBooking(cancelBookingId)) {
                            System.out.println("Booking cancelled successfully!");
                        } else {
                            System.out.println("Failed to cancel booking!");
                        }
                        break;
                        
                    case 8:
                        System.out.println("\n" + "=".repeat(60));
                        System.out.println("     Thank you for using Ticket Booking System!");
                        System.out.println("=".repeat(60));
                        scanner.close();
                        System.exit(0);
                        break;
                        
                    default:
                        System.out.println("Invalid choice! Please enter a number between 1-8.");
                        break;
                }
                
                // Wait for user to press Enter before showing menu again
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
                
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine(); // clear invalid input
            }
        }
    }
}
