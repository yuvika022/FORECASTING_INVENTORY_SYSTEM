package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ForecastPage extends JFrame {
    JTable table;
    DefaultTableModel model;

    public ForecastPage() {
        setTitle("Inventory Forecasting");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new Object[]{"Product", "Current Stock", "Avg Monthly Sales", "Suggested Order"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table));

        calculateForecast();
        setVisible(true);
    }

    void calculateForecast() {
        try {
            Connection con = DBConnection.getConnection();
            // Query to get average sales per product
            String query = "SELECT p.product_name, p.current_stock, AVG(s.quantity_sold) as avg_sales " +
                           "FROM products p LEFT JOIN sales s ON p.product_id = s.product_id " +
                           "GROUP BY p.product_id";
            
            ResultSet rs = con.createStatement().executeQuery(query);
            while (rs.next()) {
                String name = rs.getString("product_name");
                int stock = rs.getInt("current_stock");
                double avg = rs.getDouble("avg_sales");
                
                // Logic: If avg sales > stock, suggest reordering
                int suggested = (int) Math.max(0, avg - stock);
                
                model.addRow(new Object[]{name, stock, String.format("%.2f", avg), suggested});
            }
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void main(String[] args) {
        new ForecastPage();
    }
}