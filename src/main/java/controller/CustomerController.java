package controller;

import controller.objects.Customers;
import controller.objects.Transaction;
import controller.objects.User;
import database.UserService;

import java.sql.SQLException;
import java.util.List;
import java.util.Random;

/**
 * Controller class for Customer operations
 * Handles customer-specific business logic and coordinates between GUI and UserService
 */
public class CustomerController extends BaseController {
    
    private UserService userService;
    
    public CustomerController() {
        this.userService = new UserService();
    }
    
    
    protected String getControllerName() {
        return "CustomerController";
    }
    
    /**
     * Authenticates customer login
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
            
            if (user != null && !user.isAdmin()) {
                logOperation("Customer logged in: " + email);
                return user;
            } else if (user != null && user.isAdmin()) {
                showError("Please use admin login page");
                return null;
            } else {
                showError("Invalid credentials");
                return null;
            }
            
        } catch (SQLException e) {
            handleSQLException(e, "customer login");
            return null;
        }
    }
    
    /**
     * Registers a new customer
     * @throws SQLException 
     */
    public boolean register(Customers newUser) throws SQLException {
            // Validate inputs
            if (!isValidString(newUser.getUsername())) {
                showError("Username cannot be empty");
            }
            
            if (!isValidEmail(newUser.getEmail())) {
                return false;
            }
            
            if (!isValidString(newUser.getPassword())) {
                return false;
            }
            
            // Create new user
            newUser.setRole("customer");
            newUser.setStatus("Not Verified");
            newUser.setVerifyCode(Verify());
            
            boolean success = userService.insertUser(newUser);
            
            return success;    
    }
    
    
    
    /**
     * Gets customer by ID
     */
    public User getCustomerByID(int userID) {
        try {
            return userService.getUserByID(userID);
        } catch (SQLException e) {
            handleSQLException(e, "fetching customer by ID");
            return null;
        }
    }
    
    /**
     * Generates a random 6-digit verification code
     */
    private String Verify() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }
    
    public boolean Verify(String email, String verifyCode) {
    	try {
	        if (userService.updateUserStatus(email, verifyCode)) {
	        	userService.updateVerifyCode(verifyCode, " ");
	        	return true;
	        }
	        return false;
        } catch (SQLException e) {
        	e.printStackTrace();
            return false;
        }
    }
    
    public boolean ExistDuplicateUser(String username, String email) {
    	try {
	    	if (userService.emailExists(email) || userService.userNameExists(username)) {
	            System.out.println("Email or Username already registered");
	            return true;
	    	}
        } catch (SQLException e) {
            handleSQLException(e, "customer registration");
            return false;
        }
		return false;
    }
    
    public List<User> getAllCustomers() {
        try {
            logOperation("Fetching all transactions");
            return userService.getAllUsers();
        } catch (SQLException e) {
            handleSQLException(e, "fetching all transactions");
            return null;
        }
    }
    
    public boolean deleteUserById(int userID) {
        try {
            boolean success = userService.deleteUser(userID);
            
            if (success) {
                logOperation("Customer deleted with ID: " + userID);
                return true;
            } else {
                showError("Failed to delete customer");
                return false;
            }
            
        } catch (SQLException e) {
            handleSQLException(e, "deleting customer by ID");
            return false;
        }
    }
    
    public boolean updateUser(Customers customer) {
        try {
            
            boolean success = userService.updateUser(customer);
            
            if (success) {
                logOperation("Completed");
                return true;
            } else {
                showError("Failed to update customer");
                return false;
            }
            
        } catch (SQLException e) {
            handleSQLException(e, "updating customer by ID");
            return false;
        }
    }
}
