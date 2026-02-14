package com.showcase;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;

public class App extends JFrame {

    private JPanel mainPanel;
    private JLabel statusLabel;

    public App() {
        setTitle("Smart Utility Dashboard - GUI Showcase");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initializeUI();
    }

    private void initializeUI() {

        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(45, 52, 54));

        // Sidebar
        JPanel sidePanel = new JPanel();
        sidePanel.setPreferredSize(new Dimension(200, 600));
        sidePanel.setBackground(new Color(9, 132, 227));
        sidePanel.setLayout(new GridLayout(6, 1, 10, 10));

        JButton dashboardBtn = createButton("Dashboard");
        JButton calculatorBtn = createButton("Calculator");
        JButton notesBtn = createButton("Notes");
        JButton aboutBtn = createButton("About");
        JButton exitBtn = createButton("Exit");

        sidePanel.add(dashboardBtn);
        sidePanel.add(calculatorBtn);
        sidePanel.add(notesBtn);
        sidePanel.add(aboutBtn);
        sidePanel.add(exitBtn);

        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(new Color(223, 230, 233));
        contentPanel.setLayout(new CardLayout());

        JPanel dashboardPanel = createDashboardPanel();
        JPanel calculatorPanel = createCalculatorPanel();
        JPanel notesPanel = createNotesPanel();
        JPanel aboutPanel = createAboutPanel();

        contentPanel.add(dashboardPanel, "Dashboard");
        contentPanel.add(calculatorPanel, "Calculator");
        contentPanel.add(notesPanel, "Notes");
        contentPanel.add(aboutPanel, "About");

        CardLayout cl = (CardLayout) contentPanel.getLayout();

        dashboardBtn.addActionListener(e -> cl.show(contentPanel, "Dashboard"));
        calculatorBtn.addActionListener(e -> cl.show(contentPanel, "Calculator"));
        notesBtn.addActionListener(e -> cl.show(contentPanel, "Notes"));
        aboutBtn.addActionListener(e -> cl.show(contentPanel, "About"));
        exitBtn.addActionListener(e -> System.exit(0));

        // Status Bar
        statusLabel = new JLabel(" Ready");
        statusLabel.setPreferredSize(new Dimension(900, 30));
        statusLabel.setOpaque(true);
        statusLabel.setBackground(new Color(99, 110, 114));
        statusLabel.setForeground(Color.WHITE);

        mainPanel.add(sidePanel, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(statusLabel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(116, 185, 255));
        button.setForeground(Color.BLACK);
        return button;
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(223, 230, 233));
        panel.add(new JLabel("Welcome to Smart Utility Dashboard"));
        return panel;
    }

    private JPanel createCalculatorPanel() {
        JPanel panel = new JPanel();
        JTextField num1 = new JTextField(5);
        JTextField num2 = new JTextField(5);
        JButton addBtn = new JButton("Add");
        JLabel result = new JLabel("Result: ");

        addBtn.addActionListener(e -> {
            try {
                int sum = Integer.parseInt(num1.getText()) + Integer.parseInt(num2.getText());
                result.setText("Result: " + sum);
                statusLabel.setText(" Calculation performed at " + LocalDateTime.now());
            } catch (Exception ex) {
                result.setText("Invalid input");
            }
        });

        panel.add(num1);
        panel.add(num2);
        panel.add(addBtn);
        panel.add(result);

        return panel;
    }

    private JPanel createNotesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea textArea = new JTextArea();
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createAboutPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("GUI Showcase Project using Maven & Swing"));
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}
