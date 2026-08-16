/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculatorgui;

/**
 *
 * @author kongolo bill
 */



import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Calculatorface {
    private JFrame frame;
    private JTextField display;
    private JTextArea historyArea;
    private String pendingOperator;
    private double firstValue;
    private StringBuilder history;
    
    // Design tokens
    private final Color DARK_BG = new Color(17, 19, 23);      // Deep dark
    private final Color LIME_ACCENT = new Color(0, 255, 136);  // Vibrant lime
    private final Color STORM_BLUE = new Color(30, 50, 80);    // Storm blue
    private final Color TEXT_COLOR = new Color(215, 221, 229); // Light text
    
    public Calculatorface() {
        frame = new JFrame("Special Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(DARK_BG);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setLayout(new BorderLayout(10, 10));
        
        // Top panel: Display + History
        JPanel topPanel = new JPanel(new BorderLayout(10, 0));
        topPanel.setBackground(DARK_BG);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
        
        // Display
        display = new JTextField();
        display.setEditable(false);
        display.setText("0");
        display.setFont(new Font("Arial", Font.BOLD, 32));
        display.setBackground(STORM_BLUE);
        display.setForeground(LIME_ACCENT);
        display.setCaretColor(LIME_ACCENT);
        display.setBorder(BorderFactory.createLineBorder(LIME_ACCENT, 2));
        display.setHorizontalAlignment(JTextField.RIGHT);
        topPanel.add(display, BorderLayout.CENTER);
        
        // History panel (right side)
        JPanel historyPanel = new JPanel(new BorderLayout(0, 5));
        historyPanel.setBackground(DARK_BG);
        historyPanel.setPreferredSize(new Dimension(150, 0));
        
        JLabel historyLabel = new JLabel("History");
        historyLabel.setFont(new Font("Arial", Font.BOLD, 11));
        historyLabel.setForeground(LIME_ACCENT);
        historyPanel.add(historyLabel, BorderLayout.NORTH);
        
        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 10));
        historyArea.setBackground(STORM_BLUE);
        historyArea.setForeground(TEXT_COLOR);
        historyArea.setLineWrap(true);
        historyArea.setWrapStyleWord(true);
        historyArea.setBorder(BorderFactory.createLineBorder(LIME_ACCENT, 1));
        
        JScrollPane scrollPane = new JScrollPane(historyArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        historyPanel.add(scrollPane, BorderLayout.CENTER);
        
        topPanel.add(historyPanel, BorderLayout.EAST);
        frame.add(topPanel, BorderLayout.NORTH);
        
        // Button panel
        JPanel centerPanel = new JPanel(new BorderLayout(0, 10));
        centerPanel.setBackground(DARK_BG);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));
        
        String[] keys = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };
        
        JPanel keypad = new JPanel(new GridLayout(4, 4, 5, 5));
        keypad.setBackground(DARK_BG);
        
        for (String key : keys) {
            JButton button = createButton(key);
            keypad.add(button);
        }
        
        centerPanel.add(keypad, BorderLayout.CENTER);
        
        // Clear and Delete buttons
        JPanel controlPanel = new JPanel(new GridLayout(1, 2, 5, 0));
        controlPanel.setBackground(DARK_BG);
        JButton clearBtn = createButton("C");
        clearBtn.setFont(new Font("Arial", Font.BOLD, 12));
        JButton deleteBtn = createButton("←");
        deleteBtn.setFont(new Font("Arial", Font.BOLD, 12));
        controlPanel.add(clearBtn, BorderLayout.WEST);
        controlPanel.add(deleteBtn, BorderLayout.EAST);
        
        clearBtn.addActionListener(e -> clearDisplay());
        deleteBtn.addActionListener(e -> deleteLastChar());
        
        centerPanel.add(controlPanel, BorderLayout.SOUTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        
        history = new StringBuilder();
        frame.setSize(450, 550);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    private JButton createButton(String label) {
        JButton button = new JButton(label);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        
        // Color code: operators are lime, equals is bright lime, numbers are neutral
        if (label.matches("[+\\-*/]")) {
            button.setBackground(LIME_ACCENT);
            button.setForeground(DARK_BG);
        } else if (label.equals("=")) {
            button.setBackground(LIME_ACCENT);
            button.setForeground(DARK_BG);
            button.setFont(new Font("Arial", Font.BOLD, 16));
        } else {
            button.setBackground(STORM_BLUE);
            button.setForeground(LIME_ACCENT);
            button.setBorder(BorderFactory.createLineBorder(LIME_ACCENT, 1));
        }
        
        button.addActionListener(this::handleKeyPress);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private void handleKeyPress(ActionEvent event) {
        String key = ((JButton) event.getSource()).getText();
        
        if (key.matches("[0-9]")) {
            if (display.getText().equals("0")) {
                display.setText(key);
            } else {
                display.setText(display.getText() + key);
            }
        } else if (key.equals(".")) {
            if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        } else if (key.equals("=")) {
            double result = evaluate();
            String calculation = firstValue + " " + pendingOperator + " " + display.getText() + " = " + result;
            addToHistory(calculation);
            display.setText(String.valueOf(result));
            pendingOperator = null;
        } else if (key.equals("C")) {
            clearDisplay();
        } else if (key.equals("←")) {
            deleteLastChar();
        } else {
            // Operator
            if (!display.getText().isEmpty()) {
                try {
                    firstValue = Double.parseDouble(display.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter valid numbers");
                    return;
                }
            }
            pendingOperator = key;
            display.setText("");
        }
    }
    
    private double evaluate() {
        try {
            double secondValue = Double.parseDouble(display.getText());
            
            if (pendingOperator == null) {
                return secondValue;
            }
            
            switch (pendingOperator) {
                case "+":
                    return firstValue + secondValue;
                case "-":
                    return firstValue - secondValue;
                case "*":
                    return firstValue * secondValue;
                case "/":
                    if (secondValue == 0) {
                        JOptionPane.showMessageDialog(null, "Cannot divide by zero");
                        return firstValue;
                    }
                    return firstValue / secondValue;
                default:
                    return secondValue;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input");
            return 0;
        }
    }
    
    private void addToHistory(String calculation) {
        if (history.length() > 0) {
            history.insert(0, calculation + "\n");
        } else {
            history.append(calculation);
        }
        
        // Keep only last 10 calculations
        String[] lines = history.toString().split("\n");
        if (lines.length > 10) {
            StringBuilder trimmed = new StringBuilder();
            for (int i = 0; i < 10; i++) {
                trimmed.append(lines[i]);
                if (i < 9) trimmed.append("\n");
            }
            history = trimmed;
        }
        
        historyArea.setText(history.toString());
    }
    
    private void clearDisplay() {
        display.setText("0");
        pendingOperator = null;
        firstValue = 0;
    }
    
    private void deleteLastChar() {
        String current = display.getText();
        if (current.length() > 1) {
            display.setText(current.substring(0, current.length() - 1));
        } else {
            display.setText("0");
        }
    }
    
 
}