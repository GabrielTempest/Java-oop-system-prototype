package controller;

import controller.objects.Property;
import database.PropertyService;
import java.sql.SQLException;
import java.util.List;

/**
 * Controller class for Property operations
 * Handles property-specific business logic and coordinates between GUI and PropertyService
 */
public class PropertyController extends BaseController {
    
    private PropertyService propertyService;
    
    public PropertyController() {
        this.propertyService = new PropertyService();
    }
    
    protected String getControllerName() {
        return "PropertyController";
    }
    
    /**
     * Adds a new property to the system
     */
    public boolean addProperty(String title, String address, double size, double price, String description) {
        try {
            // Validate inputs
            if (!isValidString(title)) {
                showError("Property title cannot be empty");
                return false;
            }
            
            if (!isValidString(address)) {
                showError("Property address cannot be empty");
                return false;
            }
            
            if (!isPositiveNumber(size)) {
                showError("Property size must be greater than 0");
                return false;
            }
            
            if (!isPositiveNumber(price)) {
                showError("Property price must be greater than 0");
                return false;
            }
            
            // Create new property
            Property property = new Property();
            property.setTitle(title);
            property.setAddress(address);
            property.setSize(size);
            property.setPrice(price);
            property.setStatus("Available");
            property.setDescription(description != null ? description : "");
            
            boolean success = propertyService.insertProperty(property);
            
            if (success) {
                showSuccess("Property added successfully");
                logOperation("Property added: " + title);
            } else {
                showError("Failed to add property");
            }
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "adding property");
            return false;
        }
    }
    
    /**
     * Updates an existing property
     */
    public boolean updateProperty(Property property) {
        try {
            // Validate inputs
            if (!isValidString(property.getTitle())) {
                showError("Property title cannot be empty");
                return false;
            }
            
            if (!isValidString(property.getAddress())) {
                showError("Property address cannot be empty");
                return false;
            }
            
            if (!isPositiveNumber(property.getSize())) {
                showError("Property size must be greater than 0");
                return false;
            }
            
            if (!isPositiveNumber(property.getPrice())) {
                showError("Property price must be greater than 0");
                return false;
            }
            
            boolean success = propertyService.updateProperty(property);
            
            if (success) {
                showSuccess("Property updated successfully");
                logOperation("Property updated: ID " + property.getPropertyID());
            } else {
                showError("Failed to update property");
            }
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "updating property");
            return false;
        }
    }
    
    /**
     * Deletes a property from the system
     */
    public boolean deleteProperty(int propertyID) {
        try {
            // Check if property is sold or reserved
            Property property = propertyService.getPropertyByID(propertyID);
            if (property != null && !property.getStatus().equals("Available")) {
                showError("Cannot delete property that is " + property.getStatus());
                return false;
            }
            
            if (!showConfirmation("Are you sure you want to delete this property?")) {
                return false;
            }
            
            boolean success = propertyService.deleteProperty(propertyID);
            
            if (success) {
                showSuccess("Property deleted successfully");
                logOperation("Property deleted: ID " + propertyID);
            } else {
                showError("Failed to delete property");
            }
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "deleting property");
            return false;
        }
    }
    
    /**
     * Gets all properties
     */
    public List<Property> getAllProperties() {
        try {
            logOperation("Fetching all properties");
            return propertyService.getAllProperties();
        } catch (SQLException e) {
            handleSQLException(e, "fetching all properties");
            return null;
        }
    }
    
    /**
     * Gets available properties only
     */
    public List<Property> getAvailableProperties() {
        try {
            logOperation("Fetching available properties");
            return propertyService.getAvailableProperties();
        } catch (SQLException e) {
            handleSQLException(e, "fetching available properties");
            return null;
        }
    }
    
    /**
     * Gets properties by status
     */
    public List<Property> getPropertiesByStatus(String status) {
        try {
            logOperation("Fetching properties with status: " + status);
            return propertyService.getPropertiesByStatus(status);
        } catch (SQLException e) {
            handleSQLException(e, "fetching properties by status");
            return null;
        }
    }
   
    
    /**
     * Gets property by ID
     */
    public Property getPropertyByID(int propertyID) {
        try {
            return propertyService.getPropertyByID(propertyID);
        } catch (SQLException e) {
            handleSQLException(e, "fetching property by ID");
            return null;
        }
    }
    
    /**
     * Updates property status
     */
    public boolean updatePropertyStatus(String propertyID, String status) {
        try {
            boolean success = propertyService.updatePropertyStatus(propertyID, status);
            
            if (success) {
                logOperation("Property status updated: ID " + propertyID + " to " + status);
            }
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "updating property status");
            return false;
        }
    }
    
    /**
     * Checks if property is available
     */
    public boolean isPropertyAvailable(String propertyID) {
        try {
            return propertyService.isPropertyAvailable(propertyID);
        } catch (SQLException e) {
            handleSQLException(e, "checking property availability");
            return false;
        }
    }
    
    /**
     * Gets total property count
     */
    public int getTotalPropertyCount() {
        try {
            return propertyService.getTotalCount();
        } catch (SQLException e) {
            handleSQLException(e, "counting properties");
            return 0;
        }
    }
    
}
