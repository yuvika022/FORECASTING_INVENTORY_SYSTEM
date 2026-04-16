package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;

public class ProductPage extends JFrame implements ActionListener {

    JTextField txtName, txtCategory, txtStock, txtMinStock, txtPrice, txtSupplierID, txtSearch;
    JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch;
    JTable table;
    DefaultTableModel model;

    public ProductPage() {
        setTitle("Product Management");
        setSize(900, 550);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- UI Setup ---
        JLabel l1 = new JLabel("Product Name:"); l1.setBounds(20, 20, 120, 25); add(l1);
        txtName = new JTextField(); txtName.setBounds(140, 20, 150, 25); add(txtName);
        
        JLabel l2 = new JLabel("Category:"); l2.setBounds(20, 60, 120, 25); add(l2);
        txtCategory = new JTextField(); txtCategory.setBounds(140, 60, 150, 25); add(txtCategory);

        JLabel l3 = new JLabel("Current Stock:"); l3.setBounds(20, 100, 120, 25); add(l3);
        txtStock = new JTextField(); txtStock.setBounds(140, 100, 150, 25); add(txtStock);

        JLabel l4 = new JLabel("Minimum Stock:"); l4.setBounds(20, 140, 120, 25); add(l4);
        txtMinStock = new JTextField(); txtMinStock.setBounds(140, 140, 150, 25); add(txtMinStock);

        JLabel l5 = new JLabel("Unit Price:"); l5.setBounds(20, 180, 120, 25); add(l5);
        txtPrice = new JTextField(); txtPrice.setBounds(140, 180, 150, 25); add(txtPrice);

        JLabel l6 = new JLabel("Supplier ID:"); l6.setBounds(20, 220, 120, 25); add(l6);
        txtSupplierID = new JTextField(); txtSupplierID.setBounds(140, 220, 150, 25); add(txtSupplierID);

        btnAdd = new JButton("Add"); btnAdd.setBounds(20, 270, 80, 30); btnAdd.addActionListener(this); add(btnAdd);
        btnUpdate = new JButton("Update"); btnUpdate.setBounds(110, 270, 80, 30); btnUpdate.addActionListener(this); add(btnUpdate);
        btnDelete = new JButton("Delete"); btnDelete.setBounds(200, 270, 80, 30); btnDelete.addActionListener(this); add(btnDelete);
        btnClear = new JButton("Clear"); btnClear.setBounds(290, 270, 80, 30); btnClear.addActionListener(this); add(btnClear);

        JLabel lSearch = new JLabel("Search:"); lSearch.setBounds(20, 320, 60, 25); add(lSearch);
        txtSearch = new JTextField(); txtSearch.setBounds(80, 320, 200, 25); add(txtSearch);
        btnSearch = new JButton("Search"); btnSearch.setBounds(290, 320, 80, 25); btnSearch.addActionListener(this); add(btnSearch);

        model = new DefaultTableModel(new String[]{"ID", "Name", "Category", "Stock", "Min Stock", "Price", "Supplier ID"}, 0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table); sp.setBounds(400, 20, 470, 470); add(sp);

        loadTable("");
        setVisible(true);
    }

    // Method defined OUTSIDE the constructor
    public void loadTable(String search) {
        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement("SELECT * FROM products WHERE product_name LIKE ?");
            pst.setString(1, "%" + search + "%");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt("product_id"), rs.getString("product_name"), rs.getString("category"), 
                                          rs.getInt("current_stock"), rs.getInt("minimum_stock"), rs.getDouble("unit_price"), rs.getInt("supplier_id")});
            }
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    // Method required by ActionListener
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAdd) {
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement("INSERT INTO products (product_name, category, current_stock, minimum_stock, unit_price, supplier_id) VALUES (?,?,?,?,?,?)");
                pst.setString(1, txtName.getText()); pst.setString(2, txtCategory.getText());
                pst.setInt(3, Integer.parseInt(txtStock.getText())); pst.setInt(4, Integer.parseInt(txtMinStock.getText()));
                pst.setDouble(5, Double.parseDouble(txtPrice.getText())); pst.setInt(6, Integer.parseInt(txtSupplierID.getText()));
                pst.executeUpdate();
                loadTable("");
                con.close();
            } catch (Exception ex) { ex.printStackTrace(); }
        }
        else if (e.getSource() == btnClear) {
            txtName.setText(""); txtCategory.setText(""); txtStock.setText(""); txtMinStock.setText(""); txtPrice.setText(""); txtSupplierID.setText("");
        }
        else if (e.getSource() == btnSearch) {
            loadTable(txtSearch.getText());
        }
    }

    public static void main(String[] args) {
        new ProductPage();
    }
}