package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;

public class SalesPage extends JFrame implements ActionListener {

    JComboBox<String> cmbProduct;
    JTextField txtQuantity, txtDate, txtTotal;
    JButton btnSave, btnClear;
    JTable table;
    DefaultTableModel model;
    int[] productIds;

    public SalesPage() {
        setTitle("Sales Management");
        setSize(900, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Product:");
        l1.setBounds(20, 30, 100, 25);
        add(l1);
        cmbProduct = new JComboBox<>();
        cmbProduct.setBounds(130, 30, 200, 25);
        add(cmbProduct);

        JLabel l2 = new JLabel("Quantity:");
        l2.setBounds(20, 70, 100, 25);
        add(l2);
        txtQuantity = new JTextField();
        txtQuantity.setBounds(130, 70, 200, 25);
        add(txtQuantity);

        JLabel l3 = new JLabel("Sale Date (YYYY-MM-DD):");
        l3.setBounds(20, 110, 180, 25);
        add(l3);
        txtDate = new JTextField();
        txtDate.setBounds(200, 110, 130, 25);
        add(txtDate);

        JLabel l4 = new JLabel("Total Amount:");
        l4.setBounds(20, 150, 100, 25);
        add(l4);
        txtTotal = new JTextField();
        txtTotal.setBounds(130, 150, 200, 25);
        add(txtTotal);

        btnSave = new JButton("Save Sale");
        btnSave.setBounds(60, 210, 120, 30);
        btnSave.addActionListener(this);
        add(btnSave);

        btnClear = new JButton("Clear");
        btnClear.setBounds(200, 210, 100, 30);
        btnClear.addActionListener(this);
        add(btnClear);

        // Table
        model = new DefaultTableModel();
        model.addColumn("Sale ID");
        model.addColumn("Product ID");
        model.addColumn("Quantity");
        model.addColumn("Date");
        model.addColumn("Total");

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(380, 20, 490, 430);
        add(sp);

        loadProducts();
        loadTable();
        setVisible(true);
    }

    void loadProducts() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT product_id, product_name FROM products";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            java.util.List<Integer> ids = new java.util.ArrayList<>();
            while (rs.next()) {
                cmbProduct.addItem(rs.getString("product_name"));
                ids.add(rs.getInt("product_id"));
            }
            productIds = ids.stream().mapToInt(i -> i).toArray();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void loadTable() {
        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM sales";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("sale_id"),
                    rs.getInt("product_id"),
                    rs.getInt("quantity_sold"),
                    rs.getString("sale_date"),
                    rs.getDouble("total_amount")
                });
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSave) {
            try {
                int selectedIndex = cmbProduct.getSelectedIndex();
                int productId = productIds[selectedIndex];
                int qty = Integer.parseInt(txtQuantity.getText());
                String date = txtDate.getText();
                double total = Double.parseDouble(txtTotal.getText());

                Connection con = DBConnection.getConnection();

                // insert sale
                String query = "INSERT INTO sales (product_id, quantity_sold, sale_date, total_amount) VALUES (?,?,?,?)";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setInt(1, productId);
                pst.setInt(2, qty);
                pst.setString(3, date);
                pst.setDouble(4, total);
                pst.executeUpdate();

                // reduce stock
                String updateStock = "UPDATE products SET current_stock = current_stock - ? WHERE product_id = ?";
                PreparedStatement pst2 = con.prepareStatement(updateStock);
                pst2.setInt(1, qty);
                pst2.setInt(2, productId);
                pst2.executeUpdate();

                JOptionPane.showMessageDialog(this, "Sale Saved!");
                loadTable();
                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error saving sale");
            }
        }

        if (e.getSource() == btnClear) {
            txtQuantity.setText("");
            txtDate.setText("");
            txtTotal.setText("");
        }
    }

    public static void main(String[] args) {
        new SalesPage();
    }
}