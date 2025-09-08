@echo off
echo Compiling Ticket Booking System...

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile all Java files
javac -cp "lib/mysql-connector-java-8.0.28.jar;." src/com/ticketbooking/**/*.java -d bin/

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Running Ticket Booking System...
    echo.
    java -cp "lib/mysql-connector-java-8.0.28.jar;bin" com.ticketbooking.utility.TicketBookingUtility
) else (
    echo Compilation failed!
    pause
)
