package ui;

import db.DBConnection;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PurchasePage extends JFrame implements ActionListener {
    JComboBox<String> cmbProduct;
    JTextField txtQty, txtCost;
    JButton btnPurchase;
    int[] productIds; 

    public PurchasePage() {
        setTitle("Purchase Management");
        setSize(400, 300);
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
        txtQty = new JTextField();
        txtQty.setBounds(130, 70, 200, 25);
        add(txtQty);

        JLabel l3 = new JLabel("Cost:");
        l3.setBounds(20, 110, 100, 25);
        add(l3);
        txtCost = new JTextField();
        txtCost.setBounds(130, 110, 200, 25);
        add(txtCost);

        btnPurchase = new JButton("Confirm Purchase");
        btnPurchase.setBounds(130, 160, 150, 30);
        btnPurchase.addActionListener(this);
        add(btnPurchase);

        loadProducts();
        setVisible(true);
    }

    void loadProducts() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT product_id, product_name FROM products";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            List<Integer> ids = new ArrayList<>();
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

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnPurchase) {
            try {
                int qty = Integer.parseInt(txtQty.getText());
                int pid = productIds[cmbProduct.getSelectedIndex()];
                
                Connection con = DBConnection.getConnection();
                
                // 1. Insert into purchases
                String sql1 = "INSERT INTO purchases (product_id, quantity_added, purchase_date, purchase_cost) VALUES (?, ?, CURDATE(), ?)";
                PreparedStatement pst1 = con.prepareStatement(sql1);
                pst1.setInt(1, pid);
                pst1.setInt(2, qty);
                pst1.setDouble(3, Double.parseDouble(txtCost.getText()));
                pst1.executeUpdate();

                // 2. Update stock (ADD)
                String sql2 = "UPDATE products SET current_stock = current_stock + ? WHERE product_id = ?";
                PreparedStatement pst2 = con.prepareStatement(sql2);
                pst2.setInt(1, qty);
                pst2.setInt(2, pid);
                pst2.executeUpdate();

                JOptionPane.showMessageDialog(this, "Purchase Complete! Stock Updated.");
                con.close();
            } catch (Exception ex) { 
                ex.printStackTrace(); 
                JOptionPane.showMessageDialog(this, "Error in processing purchase.");
            }
        }
    }

    public static void main(String[] args) {
        new PurchasePage();
    }
}