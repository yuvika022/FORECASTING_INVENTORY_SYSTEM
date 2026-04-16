package ui;

import db.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;

public class SupplierPage extends JFrame implements ActionListener {
    JTextField txtName, txtContact, txtPhone, txtEmail, txtAddress;
    JButton btnAdd, btnClear;
    JTable table;
    DefaultTableModel model;

    public SupplierPage() {
        setTitle("Supplier Management");
        setSize(800, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Name:"); l1.setBounds(20, 20, 100, 25); add(l1);
        txtName = new JTextField(); txtName.setBounds(120, 20, 150, 25); add(txtName);
        
        JLabel l2 = new JLabel("Contact:"); l2.setBounds(20, 60, 100, 25); add(l2);
        txtContact = new JTextField(); txtContact.setBounds(120, 60, 150, 25); add(txtContact);
        
        JLabel l3 = new JLabel("Phone:"); l3.setBounds(20, 100, 100, 25); add(l3);
        txtPhone = new JTextField(); txtPhone.setBounds(120, 100, 150, 25); add(txtPhone);

        btnAdd = new JButton("Add Supplier");
        btnAdd.setBounds(20, 200, 150, 30);
        btnAdd.addActionListener(this);
        add(btnAdd);

        model = new DefaultTableModel(new Object[]{"ID", "Name", "Contact", "Phone"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table)).setBounds(300, 20, 450, 300);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAdd) {
            try {
                Connection con = DBConnection.getConnection();
                String sql = "INSERT INTO suppliers (supplier_name, contact_person, phone) VALUES (?,?,?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, txtName.getText());
                pst.setString(2, txtContact.getText());
                pst.setString(3, txtPhone.getText());
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Supplier Added!");
                con.close();
            } catch (Exception ex) { ex.printStackTrace(); }
        }
    }

    public static void main(String[] args) {
        new SupplierPage();
    }
}