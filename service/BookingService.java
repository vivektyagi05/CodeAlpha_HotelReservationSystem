package service;

import model.Room;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BookingService {

    private List<Room> rooms;
    private final String FILE_NAME = "bookings.txt";

    public BookingService() {
        rooms = new ArrayList<>();
        initializeRooms();
        loadBookingsFromFile();
    }

    // Initialize predefined rooms
    private void initializeRooms() {
        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Standard", 1000));
        rooms.add(new Room(201, "Deluxe", 2000));
        rooms.add(new Room(202, "Deluxe", 2000));
        rooms.add(new Room(301, "Suite", 3000));
    }

    // Get all rooms
    public List<Room> getAllRooms() {
        return rooms;
    }

    // Book a room
    public boolean bookRoom(int roomNumber, String customerName) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && !room.isBooked()) {
                room.book(customerName);
                saveBookingsToFile();
                return true;
            }
        }
        return false;
    }

    // Cancel booking
    public boolean cancelBooking(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && room.isBooked()) {
                room.cancelBooking();
                saveBookingsToFile();
                return true;
            }
        }
        return false;
    }

    // Save booked rooms to file
    private void saveBookingsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Room room : rooms) {
                if (room.isBooked()) {
                    writer.println(room.getRoomNumber() + "," + room.getCustomerName());
                }
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings.");
        }
    }

    // Load bookings from file
    private void loadBookingsFromFile() {

        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");
                int roomNumber = Integer.parseInt(parts[0]);
                String customerName = parts[1];

                for (Room room : rooms) {
                    if (room.getRoomNumber() == roomNumber) {
                        room.book(customerName);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading bookings.");
        }
    }
}