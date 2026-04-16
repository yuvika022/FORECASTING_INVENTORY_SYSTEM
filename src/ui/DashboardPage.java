package ui;

import javax.swing.*;
import java.awt.event.*;

public class DashboardPage extends JFrame implements ActionListener {
    JButton btnProducts, btnSuppliers, btnSales, btnPurchases, btnForecast, btnAlerts, btnLogout;

    public DashboardPage() {
        setTitle("Dashboard");
        setSize(700, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnProducts = new JButton("Products");
        btnProducts.setBounds(60, 50, 150, 40);
        btnProducts.addActionListener(this);
        add(btnProducts);

        btnSuppliers = new JButton("Suppliers");
        btnSuppliers.setBounds(250, 50, 150, 40);
        btnSuppliers.addActionListener(this);
        add(btnSuppliers);

        btnSales = new JButton("Sales");
        btnSales.setBounds(440, 50, 150, 40);
        btnSales.addActionListener(this);
        add(btnSales);

        btnPurchases = new JButton("Purchases");
        btnPurchases.setBounds(60, 150, 150, 40);
        btnPurchases.addActionListener(this);
        add(btnPurchases);

        btnForecast = new JButton("Forecast");
        btnForecast.setBounds(250, 150, 150, 40);
        btnForecast.addActionListener(this);
        add(btnForecast);

        btnAlerts = new JButton("Alerts");
        btnAlerts.setBounds(440, 150, 150, 40);
        btnAlerts.addActionListener(this);
        add(btnAlerts);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(250, 250, 150, 40);
        btnLogout.addActionListener(this);
        add(btnLogout);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnProducts) new ProductPage();
        else if (e.getSource() == btnSales) new SalesPage();
        else if (e.getSource() == btnPurchases) new PurchasePage();
        else if (e.getSource() == btnSuppliers) new SupplierPage();
        else if (e.getSource() == btnForecast) new ForecastPage();
        else if (e.getSource() == btnAlerts) new AlertsPage();
        else if (e.getSource() == btnLogout) {
            new LoginPage();
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardPage());
    }
}