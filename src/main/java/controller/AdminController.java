package controller;

import controller.objects.User;
import database.UserService;
import java.sql.SQLException;
import java.util.List;

/**
 * Controller class for Admin operations
 * Handles admin-specific business logic and coordinates between GUI and UserService
 */
public class AdminController extends BaseController {
    
    private UserService userService;
    
    public AdminController() {
        this.userService = new UserService();
    }
    
    @Override
    protected String getControllerName() {
        return "AdminController";
    }
    
    /**
     * Authenticates admin login
     * Returns User object if successful, null otherwise
     */
    public User login(String email, String password) {
        try {
            // Validate inputs
            if (!isValidEmail(email)) {
                showError("Invalid email format");
                return null;
            }
            
            if (!isValidString(password)) {
                showError("Password cannot be empty");
                return null;
            }
            
            // Attempt login
            User user = userService.login(email, password);
            
            if (user != null && user.isAdmin()) {
                logOperation("Admin logged in: " + email);
                return user;
            } else if (user != null && !user.isAdmin()) {
                showError("Access denied. Admin privileges required.");
                return null;
            } else {
                showError("Invalid credentials");
                return null;
            }
            
        } catch (SQLException e) {
            handleSQLException(e, "admin login");
            return null;
        }
    }
    
    /**
     * Gets all customers 
     */
    public List<User> getAllCustomers() {
        try {
            logOperation("Admin fetching all customers");
            return userService.getUsersByRole("customer");
        } catch (SQLException e) {
            handleSQLException(e, "fetching customers");
            return null;
        }
    }
    
    
    /**
     * Deletes a user from the system
     */
    public boolean deleteUser(int userID) {
        try {
            if (!showConfirmation("Are you sure you want to permanently delete this user? This action cannot be undone.")) {
                return false;
            }
            
            boolean success = userService.deleteUser(userID);
            
            if (success) {
                showSuccess("User deleted successfully");
                logOperation("Admin deleted user ID: " + userID);
            } else {
                showError("Failed to delete user");
            }
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "deleting user");
            return false;
        }
    }
    
    /**
     * Gets user by ID
     */
    public User getUserByID(int userID) {
        try {
            return userService.getUserByID(userID);
        } catch (SQLException e) {
            handleSQLException(e, "fetching user by ID");
            return null;
        }
    }
    
    /**
     * Updates user information
     */
    public boolean updateUser(User user) {
        try {
            // Validate user data
            if (!isValidString(user.getUsername())) {
                showError("Username cannot be empty");
                return false;
            }
            
            if (!isValidEmail(user.getEmail())) {
                showError("Invalid email format");
                return false;
            }
            
            boolean success = userService.updateUser(user);
            
            if (success) {
                showSuccess("User updated successfully");
                logOperation("Admin updated user ID: " + user.getUserID());
            } else {
                showError("Failed to update user");
            }
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "updating user");
            return false;
        }
    }
    
    /**
     * Gets total user count
     */
    public int getTotalUserCount() {
        try {
            return userService.getTotalUserCount();
        } catch (SQLException e) {
            handleSQLException(e, "counting users");
            return 0;
        }
    }
}