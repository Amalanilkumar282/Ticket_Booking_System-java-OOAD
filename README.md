# Ticket Booking System

A comprehensive Java-based ticket booking system that manages users, events, venues, bookings, and payments with full booking history functionality.

## Project Structure

```
src/
└── com/
    └── ticketbooking/
        ├── dbconnection/
        │   └── DBConnection.java          # Database connection management
        ├── entity/                        # Entity classes (POJOs)
        │   ├── User.java
        │   ├── Venue.java
        │   ├── Event.java
        │   ├── Booking.java
        │   ├── BookingTicket.java
        │   ├── Ticket.java
        │   └── Payment.java
        ├── dao/                          # Data Access Objects
        │   ├── UserDAO.java
        │   ├── UserDAOImpl.java
        │   ├── BookingDAO.java
        │   ├── BookingDAOImpl.java
        │   ├── EventDAO.java
        │   └── EventDAOImpl.java
        ├── service/                      # Business Logic Layer
        │   ├── UserService.java
        │   ├── UserServiceImpl.java
        │   ├── BookingService.java
        │   └── BookingServiceImpl.java
        └── utility/
            └── TicketBookingUtility.java # Main application entry point
```

## Database Schema

The system uses the following database tables:

- **users**: Store user information (customers, admins, organizers)
- **venues**: Store venue details
- **events**: Store event information
- **bookings**: Store booking records
- **booking_tickets**: Store ticket type details for each booking
- **tickets**: Store individual ticket seat assignments
- **payments**: Store payment information

## Setup Instructions

### 1. Database Setup

1. Ensure MySQL is installed and running
2. Run the `database_schema.sql` script to create the database and sample data:
   ```sql
   mysql -u root -p < database_schema.sql
   ```

### 2. Update Database Connection

Update the database connection details in `DBConnection.java` if needed:
- Database URL: `jdbc:mysql://localhost:3306/ticket_booking_db`
- Username: `root`
- Password: `experion@123` (update as per your MySQL setup)

### 3. Compile and Run

1. Ensure MySQL Connector JAR is in the classpath
2. Compile the Java files:
   ```bash
   javac -cp "lib/mysql-connector-java-8.0.28.jar;." src/com/ticketbooking/**/*.java -d bin/
   ```
3. Run the application:
   ```bash
   java -cp "lib/mysql-connector-java-8.0.28.jar;bin" com.ticketbooking.utility.TicketBookingUtility
   ```

## Features

### User Management
- Register new users (customers, admins, organizers)
- View all users
- View users by role
- User authentication and role-based access

### Booking History (Core Feature)
- **View All Booking History**: Display comprehensive booking records for all users
- **User-Specific Booking History**: View booking history for a specific user
- **Detailed Booking Information**: Show complete booking details including:
  - Customer information
  - Event details
  - Booking status
  - Payment information
  - Ticket details

### Booking Management
- View booking details
- Cancel bookings
- Update booking status

### Data Display Features
- Formatted console output with aligned columns
- Comprehensive information display
- Error handling and validation

## Menu Options

1. **View All Users**: Display all registered users in the system
2. **Register New User**: Add a new user to the system
3. **View Users by Role**: Filter users by their role (customer/admin/organizer)
4. **View All Booking History**: Display booking history for all users (GENERAL HISTORY)
5. **View User Specific Booking History**: Display booking history for a specific user (SPECIFIC HISTORY)
6. **View Booking Details**: Show detailed information for a specific booking
7. **Cancel Booking**: Cancel an existing booking
8. **Exit**: Close the application

## Key Classes

### Entity Classes
- `User`: Represents system users with roles
- `Event`: Represents events with venue and organizer information
- `Booking`: Represents booking records with status and pricing
- `BookingTicket`: Represents ticket types within a booking
- `Ticket`: Represents individual tickets with seat assignments
- `Payment`: Represents payment transactions

### Service Classes
- `BookingServiceImpl`: Core booking history functionality
- `UserServiceImpl`: User management operations

### DAO Classes
- `BookingDAOImpl`: Database operations for bookings
- `UserDAOImpl`: Database operations for users
- `EventDAOImpl`: Database operations for events

## Database Relationships

- Events belong to venues and have organizers (users)
- Bookings link users to events
- Booking tickets define ticket types and quantities for bookings
- Tickets represent individual seat assignments
- Payments track financial transactions for bookings

## Sample Data

The system comes with pre-populated sample data including:
- 5 sample users (customers, admin, organizer)
- 4 sample venues
- 4 sample events
- 5 sample bookings with various statuses
- Complete ticket and payment records

## Error Handling

- Database connection error handling
- Input validation
- Graceful error messages
- Exception handling throughout the application

## Technologies Used

- **Java 8+**: Core programming language
- **MySQL**: Database management system
- **JDBC**: Database connectivity
- **Maven/Manual**: Dependency management (MySQL Connector)

## Future Enhancements

- Event booking functionality
- Seat selection interface
- Payment processing integration
- Email notifications
- Web-based interface
- Reporting and analytics
- Advanced search and filtering
