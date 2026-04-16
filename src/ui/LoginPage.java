package ui;

import db.DBConnection;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPage extends JFrame implements ActionListener {

    JLabel lblUsername, lblPassword;
    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin, btnClear;

    public LoginPage() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Standard Swing Labels
        lblUsername = new JLabel("Username:");
        lblUsername.setBounds(20, 30, 80, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(110, 30, 150, 25);
        add(txtUsername);

        lblPassword = new JLabel("Password:");
        lblPassword.setBounds(20, 70, 80, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(110, 70, 150, 25);
        add(txtPassword);

        // Standard Swing Buttons
        btnLogin = new JButton("Login");
        btnLogin.setBounds(60, 110, 80, 30);
        btnLogin.addActionListener(this);
        add(btnLogin);

        btnClear = new JButton("Clear");
        btnClear.setBounds(150, 110, 80, 30);
        btnClear.addActionListener(this);
        add(btnClear);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLogin) {
            String username = txtUsername.getText();
            String password = String.valueOf(txtPassword.getPassword());

            try {
                Connection con = DBConnection.getConnection();
                String query = "SELECT * FROM users WHERE username=? AND password=?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, username);
                pst.setString(2, password);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Login Successful");
                    new DashboardPage();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Username or Password");
                }
                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == btnClear) {
            txtUsername.setText("");
            txtPassword.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginPage());
    }
}