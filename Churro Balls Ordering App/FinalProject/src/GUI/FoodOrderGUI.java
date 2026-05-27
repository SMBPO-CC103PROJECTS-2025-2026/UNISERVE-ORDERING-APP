package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class FoodOrderGUI extends JFrame {
    private JButton btnCustomer, btnAdmin;
    
    // SHARED DATABASE - This stores all order statuses
    private static Map<String, String> orderStatuses = new HashMap<>();
    
    public FoodOrderGUI() {
        orderStatuses.put("ORD001", "Processing");
        orderStatuses.put("ORD002", "Ready for pickup");
        orderStatuses.put("ORD003", "Processing");
        
        setTitle("Food Order System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        
        btnCustomer = new JButton("I am a CUSTOMER");
        btnAdmin = new JButton("I am an ADMIN");
        
        btnCustomer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showCustomerScreen();
            }
        });
        
        btnAdmin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showAdminLogin();
            }
        });
        
        add(btnCustomer);
        add(btnAdmin);
        setVisible(true);
    }
    
    private void showCustomerScreen() {
        String orderId = JOptionPane.showInputDialog(this, "Enter your Order ID:");
        if (orderId != null && !orderId.isEmpty()) {
            
            String currentStatus = orderStatuses.getOrDefault(orderId, "Order not found");
            
            String message;
            if (currentStatus.equals("Ready for pickup")) {
                message = "YOUR ORDER IS READY FOR PICKUP! \n\nOrder #" + orderId + "\nStatus: " + currentStatus + "\n\nYou can now pick up your order!";
            } else if (currentStatus.equals("Completed")) {
                message = "Order #" + orderId + " is COMPLETED! \n\nThank you for ordering!";
            } else if (currentStatus.equals("Processing")) {
                message = "Order #" + orderId + "\nStatus: " + currentStatus + "\n\nPlease wait for admin to update status.";
            } else {
                message = "" + currentStatus;
            }
            
            JOptionPane.showMessageDialog(this, message);
        }
    }
    
    private void showAdminLogin() {
        JPasswordField passwordField = new JPasswordField();
        int option = JOptionPane.showConfirmDialog(this, passwordField, "Enter Admin Password", 
                           JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (option == JOptionPane.OK_OPTION) {
            String password = new String(passwordField.getPassword());
            if (password.equals("admin123")) {
                JOptionPane.showMessageDialog(this, "Admin access granted!");
                showAdminPanel();
            } else {
                JOptionPane.showMessageDialog(this, "Wrong password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void showAdminPanel() {
        JFrame adminFrame = new JFrame("Admin Control Panel");
        adminFrame.setSize(550, 500);
        adminFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        adminFrame.setLayout(new GridLayout(5, 1, 10, 10));
        
        JButton btnViewOrders = new JButton("View All Orders");
        JButton btnUpdateStatus = new JButton("Update Order Status");
        JButton btnViewPending = new JButton("View Pending Orders");
        JButton btnAddOrder = new JButton("Add New Order");
        JButton btnClose = new JButton("Close");
        
        adminFrame.add(btnViewOrders);
        adminFrame.add(btnUpdateStatus);
        adminFrame.add(btnViewPending);
        adminFrame.add(btnAddOrder);
        adminFrame.add(btnClose);
        
        btnViewOrders.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("=== ALL ORDERS ===\n\n");
            for (Map.Entry<String, String> entry : orderStatuses.entrySet()) {
                sb.append("Order #").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
            JOptionPane.showMessageDialog(adminFrame, sb.toString());
        });
        
        btnUpdateStatus.addActionListener(e -> {
            String orderId = JOptionPane.showInputDialog(adminFrame, "Enter Order ID to update:");
            if (orderId != null && !orderId.isEmpty()) {
                
                if (!orderStatuses.containsKey(orderId)) {
                    JOptionPane.showMessageDialog(adminFrame, "Order not found! Create it first using 'Add New Order'.");
                    return;
                }
                
                String currentStatus = orderStatuses.get(orderId);
                String[] statuses = {"Processing", "Ready for pickup", "Completed"};
                String newStatus = (String) JOptionPane.showInputDialog(adminFrame, 
                    "Current status: " + currentStatus + "\n\nSelect new status for Order #" + orderId + ":", 
                    "Update Status", 
                    JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);
                    
                if (newStatus != null && !newStatus.equals(currentStatus)) {
                    // UPDATE THE SHARED DATABASE
                    orderStatuses.put(orderId, newStatus);
                    JOptionPane.showMessageDialog(adminFrame, 
                        "Order #" + orderId + " updated from '" + currentStatus + "' to '" + newStatus + "'\n\nCustomer will now see this status.");
                } else if (newStatus != null) {
                    JOptionPane.showMessageDialog(adminFrame, "Status is already '" + currentStatus + "'");
                }
            }
        });
        
        btnViewPending.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("=== PENDING ORDERS ===\n\n");
            boolean hasPending = false;
            for (Map.Entry<String, String> entry : orderStatuses.entrySet()) {
                if (entry.getValue().equals("Processing")) {
                    sb.append("Order #").append(entry.getKey()).append("\n");
                    hasPending = true;
                }
            }
            if (!hasPending) {
                sb.append("No pending orders! All orders are ready or completed.");
            } else {
                sb.append("\nThese need to be updated to 'Ready for pickup'.");
            }
            JOptionPane.showMessageDialog(adminFrame, sb.toString());
        });
        
        btnAddOrder.addActionListener(e -> {
            String orderId = JOptionPane.showInputDialog(adminFrame, "Enter new Order ID:");
            if (orderId != null && !orderId.isEmpty()) {
                if (orderStatuses.containsKey(orderId)) {
                    JOptionPane.showMessageDialog(adminFrame, "Order ID already exists!");
                } else {
                    orderStatuses.put(orderId, "Processing");
                    JOptionPane.showMessageDialog(adminFrame, "Order #" + orderId + " added with status: PROCESSING");
                }
            }
        });
        
        btnClose.addActionListener(e -> adminFrame.dispose());
        
        adminFrame.setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FoodOrderGUI());
    }
}