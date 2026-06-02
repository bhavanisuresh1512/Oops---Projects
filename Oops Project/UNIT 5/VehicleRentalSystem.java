import javax.swing.*;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;
public class VehicleRentalSystem {
    interface Vehicle {
        String getType();
        int getRatePerHour();
        boolean isAvailable();
        void setAvailable(boolean status);
    }

    // ================= VEHICLE CLASSES =================
    static class Car implements Vehicle {
        private boolean available = true;
        public String getType() { return "Car"; }
        public int getRatePerHour() { return 100; }
        public boolean isAvailable() { return available; }
        public void setAvailable(boolean status) { available = status; }
    }

    static class Bike implements Vehicle {
        private boolean available = true;
        public String getType() { return "Bike"; }
        public int getRatePerHour() { return 50; }
        public boolean isAvailable() { return available; }
        public void setAvailable(boolean status) { available = status; }
    }

    static class Truck implements Vehicle {
        private boolean available = true;
        public String getType() { return "Truck"; }
        public int getRatePerHour() { return 150; }
        public boolean isAvailable() { return available; }
        public void setAvailable(boolean status) { available = status; }
    }

    // ================= FACTORY =================
    static class VehicleFactory {
        public static Vehicle createVehicle(String type) {
            switch (type) {
                case "Car": return new Car();
                case "Bike": return new Bike();
                case "Truck": return new Truck();
                default: throw new IllegalArgumentException("Invalid type");
            }
        }
    }

    // ================= SERVICE =================
    static class RentalService {
        private List<Vehicle> vehicles = new ArrayList<>();

        public void addVehicle(String type) {
            vehicles.add(VehicleFactory.createVehicle(type));
        }

        public List<Vehicle> getVehicles() {
            return vehicles;
        }

        public Vehicle rentVehicle(String type) {
            for (Vehicle v : vehicles) {
                if (v.getType().equals(type) && v.isAvailable()) {
                    v.setAvailable(false);
                    return v;
                }
            }
            return null;
        }

        public void returnAll() {
            for (Vehicle v : vehicles) {
                v.setAvailable(true);
            }
        }
    }

    // ================= THREAD =================
    static class RentalTask implements Runnable {
        private Vehicle vehicle;
        private int hours;
        private JTextArea output;

        public RentalTask(Vehicle v, int h, JTextArea o) {
            vehicle = v;
            hours = h;
            output = o;
        }

        public void run() {
            try {
                output.append("Rental started for " + vehicle.getType() + "\n");
                Thread.sleep(hours * 1000);

                int cost = hours * vehicle.getRatePerHour();
                vehicle.setAvailable(true);

                output.append("Rental completed for " + vehicle.getType() +
                        " | Cost: ₹" + cost + "\n");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // ================= MAIN METHOD (GUI) =================
    public static void main(String[] args) {

        RentalService service = new RentalService();

        JFrame frame = new JFrame("Vehicle Rental System");

        String[] types = {"Car", "Bike", "Truck"};
        JComboBox<String> vehicleBox = new JComboBox<>(types);
        JTextField hoursField = new JTextField(5);

        JButton addBtn = new JButton("Add");
        JButton viewBtn = new JButton("View");
        JButton rentBtn = new JButton("Rent");
        JButton returnBtn = new JButton("Return All");

        JTextArea output = new JTextArea(15, 40);
        output.setEditable(false);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Vehicle:"));
        panel.add(vehicleBox);
        panel.add(new JLabel("Hours:"));
        panel.add(hoursField);
        panel.add(addBtn);
        panel.add(viewBtn);
        panel.add(rentBtn);
        panel.add(returnBtn);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(output), BorderLayout.CENTER);

        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // ================= BUTTON ACTIONS =================

        addBtn.addActionListener(e -> {
            String type = (String) vehicleBox.getSelectedItem();
            service.addVehicle(type);
            output.append(type + " added\n");
        });

        viewBtn.addActionListener(e -> {
            output.append("---- Vehicles ----\n");
            int i = 1;
            for (Vehicle v : service.getVehicles()) {
                output.append(i++ + ". " + v.getType() +
                        " | Available: " + v.isAvailable() + "\n");
            }
        });

        rentBtn.addActionListener(e -> {
            try {
                String type = (String) vehicleBox.getSelectedItem();
                int hours = Integer.parseInt(hoursField.getText());

                Vehicle v = service.rentVehicle(type);

                if (v == null) {
                    output.append("No " + type + " available!\n");
                    return;
                }

                Thread t = new Thread(new RentalTask(v, hours, output));
                t.start();

            } catch (Exception ex) {
                output.append("Invalid input!\n");
            }
        });

        returnBtn.addActionListener(e -> {
            service.returnAll();
            output.append("All vehicles returned\n");
        });
    }
}