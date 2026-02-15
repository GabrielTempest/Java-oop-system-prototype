
package gui.testObject;

/**
 *
 * @author Dell
 */
public class PropertyControl {
    private boolean success;
    private String message;
        
    private Property property;
    
    public PropertyControl(Property property) {
        this.property = property;
    }
        
    public PropertyControl() {
        this.success = false;
        this.message = "Nothing";
    }
    
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    
    public void addProperty() {
        System.out.println("Property added successfully!");
    }
    public void updateProperty(){
        System.out.println("Property updated successfully!");
    }
    public void deleteProperty(){
        System.out.println("Property deleted successfully!");
    }
}
