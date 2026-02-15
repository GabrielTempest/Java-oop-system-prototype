package gui.AdminUI.dialog;

import javax.swing.*;
import java.awt.*;
public class AddPropertyDialog extends DefaultDialog{
    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;

    public AddPropertyDialog(JPanel parentPanel) {
        super(parentPanel, "Add New Client");
    }
    @Override
    protected JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        
        nameField = new JTextField(20);
        emailField = new JTextField(20);
        phoneField = new JTextField(20);
        
        panel.add(new JLabel("title:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        
        return panel;
    }

    @Override
    protected boolean validateInput() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter client name", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            nameField.requestFocus();
            return false;
        }
        
        if (emailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter client email", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            emailField.requestFocus();
            return false;
        }
        
        return true;
    }

    // Getters to retrieve data
    public String getClientName() {
        return nameField.getText().trim();
    }

    public String getClientEmail() {
        return emailField.getText().trim();
    }

    public String getClientPhone() {
        return phoneField.getText().trim();
    }
}
