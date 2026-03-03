import javax.swing.*;
import ui.HotelReservationUI;

public class Main {

    public static void main(String[] args) {

        // Apply modern Nimbus look
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            System.out.println("Nimbus look not applied.");
        }

        // Start UI safely
        SwingUtilities.invokeLater(() -> new HotelReservationUI());
    }
}