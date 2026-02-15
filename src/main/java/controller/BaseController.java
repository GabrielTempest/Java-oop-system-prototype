package controller;

import javax.swing.JOptionPane;
import java.sql.SQLException;

/**
 * Abstract base controller class
 * Provides common functionality for all controllers in the system
 * Controllers act as intermediaries between GUI and Database Services
 */
public abstract class BaseController {
    
    /**
     * Protected method to show success message
     */
    protected void showSuccess(String message) {
        JOptionPane.showMessageDialog(null, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Protected method to show error message
     */
    protected void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Protected method to show warning message
     */
    protected void showWarning(String message) {
        JOptionPane.showMessageDialog(null, message, "Warning", JOptionPane.WARNING_MESSAGE);
    }
    
    /**
     * Protected method to show confirmation dialog
     * Returns true if user confirms, false otherwise
     */
    protected boolean showConfirmation(String message) {
        int result = JOptionPane.showConfirmDialog(
            null, 
            message, 
            "Confirmation", 
            JOptionPane.YES_NO_OPTION
        );
        return result == JOptionPane.YES_OPTION;
    }
    
    /**
     * Protected method to handle SQL exceptions consistently
     */
    protected void handleSQLException(SQLException e, String operationName) {
        e.printStackTrace();
        showError("Database error during " + operationName + ": " + e.getMessage());
    }
    
    /**
     * Protected method to validate non-empty string
     */
    protected boolean isValidString(String value) {
        return value != null && !value.trim().isEmpty();
    }
    
    /**
     * Protected method to validate positive number
     */
    protected boolean isPositiveNumber(double value) {
        return value > 0;
    }
    
    /**
     * Protected method to validate email format
     */
    protected boolean isValidEmail(String email) {
        if (!isValidString(email)) return false;
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
    
    /**
     * Protected method to log operations (can be extended)
     */
    protected void logOperation(String operation) {
        System.out.println("[" + getCurrentTimestamp() + "] " + operation);
    }
    
    /**
     * Protected method to get current timestamp
     */
    protected String getCurrentTimestamp() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
    }
    
    /**
     * Abstract method that subclasses must implement
     * Returns the controller name for logging purposes
     */
    protected abstract String getControllerName();
}