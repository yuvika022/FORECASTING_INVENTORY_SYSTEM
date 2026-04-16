package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class AlertsPage extends JFrame {
    JTable table;
    DefaultTableModel model;

    public AlertsPage() {
        setTitle("Inventory Alerts");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Centers the window
        
        model = new DefaultTableModel(new Object[]{"ID", "Product", "Current Stock", "Min Stock"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table));

        loadAlerts();
        setVisible(true);
    }

    void loadAlerts() {
        model.setRowCount(0); // Clear table before loading
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT product_id, product_name, current_stock, minimum_stock FROM products WHERE current_stock <= minimum_stock";
            ResultSet rs = con.createStatement().executeQuery(query);
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getInt(4)});
            }
            con.close();
        } catch (Exception e) { 
            e.printStackTrace(); 
            JOptionPane.showMessageDialog(this, "Error loading alerts.");
        }
    }

    public static void main(String[] args) {
        new AlertsPage();
    }
}

