-- Ticket Booking System Database Schema
-- Run this script in MySQL to create the database and tables

CREATE DATABASE IF NOT EXISTS ticket_booking_db;
USE ticket_booking_db;

-- Table: users
CREATE TABLE users (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    role VARCHAR(20) NOT NULL DEFAULT 'customer', -- customer, admin, organizer
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: venues
CREATE TABLE venues (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    location VARCHAR(200),
    capacity INTEGER NOT NULL
);

-- Table: events
CREATE TABLE events (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    event_date DATE NOT NULL,
    venue_id INTEGER NOT NULL,
    organizer_id INTEGER NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (venue_id) REFERENCES venues(id),
    FOREIGN KEY (organizer_id) REFERENCES users(id)
);

-- Table: bookings
CREATE TABLE bookings (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    user_id INTEGER NOT NULL,
    event_id INTEGER NOT NULL,
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'confirmed', -- confirmed, cancelled
    total_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (event_id) REFERENCES events(id)
);

-- Table: booking_tickets
CREATE TABLE booking_tickets (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    booking_id INTEGER NOT NULL,
    ticket_type VARCHAR(50) NOT NULL, -- VIP, General, Student, etc.
    quantity INTEGER NOT NULL,
    price_per_ticket DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (booking_id) REFERENCES bookings(id)
);

-- Table: tickets
CREATE TABLE tickets (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    booking_ticket_id INTEGER NOT NULL,
    seat_no VARCHAR(20) NOT NULL,
    FOREIGN KEY (booking_ticket_id) REFERENCES booking_tickets(id)
);

-- Table: payments
CREATE TABLE payments (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    booking_id INTEGER NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    payment_method VARCHAR(50), -- credit card, UPI, PayPal
    status VARCHAR(20) DEFAULT 'pending', -- success, failed, pending
    FOREIGN KEY (booking_id) REFERENCES bookings(id)
);

-- Insert Sample Data

-- Sample Users
INSERT INTO users (name, email, phone, role) VALUES 
('John Doe', 'john.doe@email.com', '1234567890', 'customer'),
('Jane Smith', 'jane.smith@email.com', '0987654321', 'customer'),
('Admin User', 'admin@ticketbooking.com', '1111111111', 'admin'),
('Event Organizer', 'organizer@events.com', '2222222222', 'organizer'),
('Alice Johnson', 'alice.johnson@email.com', '3333333333', 'customer');

-- Sample Venues
INSERT INTO venues (name, location, capacity) VALUES 
('Grand Theater', '123 Main St, Downtown', 500),
('City Convention Center', '456 Business Ave', 1000),
('Outdoor Amphitheater', '789 Park Lane', 2000),
('Community Center', '321 Local Rd', 200);

-- Sample Events
INSERT INTO events (name, description, event_date, venue_id, organizer_id) VALUES 
('Rock Concert 2025', 'Amazing rock concert with top bands', '2025-10-15', 1, 4),
('Tech Conference 2025', 'Latest trends in technology', '2025-11-20', 2, 4),
('Comedy Night', 'Hilarious stand-up comedy show', '2025-09-30', 1, 4),
('Music Festival', 'Three-day outdoor music festival', '2025-12-05', 3, 4);

-- Sample Bookings
INSERT INTO bookings (user_id, event_id, status, total_price) VALUES 
(1, 1, 'confirmed', 150.00),
(2, 1, 'confirmed', 300.00),
(1, 2, 'confirmed', 99.99),
(5, 3, 'cancelled', 75.00),
(2, 4, 'confirmed', 250.00);

-- Sample Booking Tickets
INSERT INTO booking_tickets (booking_id, ticket_type, quantity, price_per_ticket) VALUES 
(1, 'General', 2, 75.00),
(2, 'VIP', 2, 150.00),
(3, 'General', 1, 99.99),
(4, 'Student', 1, 75.00),
(5, 'General', 2, 125.00);

-- Sample Tickets (Individual seat assignments)
INSERT INTO tickets (booking_ticket_id, seat_no) VALUES 
(1, 'A15'),
(1, 'A16'),
(2, 'VIP01'),
(2, 'VIP02'),
(3, 'B10'),
(4, 'C05'),
(5, 'D20'),
(5, 'D21');

-- Sample Payments
INSERT INTO payments (booking_id, amount, payment_method, status) VALUES 
(1, 150.00, 'credit card', 'success'),
(2, 300.00, 'UPI', 'success'),
(3, 99.99, 'PayPal', 'success'),
(4, 75.00, 'credit card', 'success'),
(5, 250.00, 'UPI', 'success');

-- Display all tables with data
SELECT 'Users Table:' as Info;
SELECT * FROM users;

SELECT 'Venues Table:' as Info;
SELECT * FROM venues;

SELECT 'Events Table:' as Info;
SELECT * FROM events;

SELECT 'Bookings Table:' as Info;
SELECT * FROM bookings;

SELECT 'Booking Tickets Table:' as Info;
SELECT * FROM booking_tickets;

SELECT 'Tickets Table:' as Info;
SELECT * FROM tickets;

SELECT 'Payments Table:' as Info;
SELECT * FROM payments;
