package ui;

import model.Room;
import service.BookingService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HotelReservationUI extends JFrame {

    private BookingService bookingService;
    private JTable table;
    private DefaultTableModel model;

    public HotelReservationUI() {

        bookingService = new BookingService();

        setTitle("Hotel Reservation System - CodeAlpha Internship");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JLabel header = new JLabel("HOTEL RESERVATION SYSTEM", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(header, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel();
        model.addColumn("Room No");
        model.addColumn("Category");
        model.addColumn("Price");
        model.addColumn("Status");

        table = new JTable(model);
        table.setRowHeight(25);

        refreshTable();

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));

        JButton bookBtn = new JButton("Book Room");
        JButton cancelBtn = new JButton("Cancel Booking");
        JButton refreshBtn = new JButton("Refresh");

        buttonPanel.add(bookBtn);
        buttonPanel.add(cancelBtn);
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Button Actions
        bookBtn.addActionListener(e -> handleBooking());
        cancelBtn.addActionListener(e -> handleCancellation());
        refreshBtn.addActionListener(e -> refreshTable());

        setVisible(true);
    }

    private void refreshTable() {

        model.setRowCount(0);

        List<Room> rooms = bookingService.getAllRooms();

        for (Room room : rooms) {

            String status = room.isBooked()
                    ? "Booked (" + room.getCustomerName() + ")"
                    : "Available";

            model.addRow(new Object[]{
                    room.getRoomNumber(),
                    room.getCategory(),
                    "₹" + room.getPrice(),
                    status
            });
        }
    }

    private void handleBooking() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a room.");
            return;
        }

        int roomNumber = (int) model.getValueAt(selectedRow, 0);
        String status = (String) model.getValueAt(selectedRow, 3);

        if (status.startsWith("Booked")) {
            JOptionPane.showMessageDialog(this, "Room is already booked.");
            return;
        }

        String customerName = JOptionPane.showInputDialog("Enter Customer Name:");

        if (customerName == null || customerName.trim().isEmpty()) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Confirm payment and book room?",
                "Payment Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = bookingService.bookRoom(roomNumber, customerName);

            if (success) {
                JOptionPane.showMessageDialog(this, "Room booked successfully!");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Booking failed.");
            }
        }
    }

    private void handleCancellation() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a room.");
            return;
        }

        int roomNumber = (int) model.getValueAt(selectedRow, 0);
        String status = (String) model.getValueAt(selectedRow, 3);

        if (!status.startsWith("Booked")) {
            JOptionPane.showMessageDialog(this, "Room is not booked.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Cancel this booking?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = bookingService.cancelBooking(roomNumber);

            if (success) {
                JOptionPane.showMessageDialog(this, "Booking cancelled.");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Cancellation failed.");
            }
        }
    }
}