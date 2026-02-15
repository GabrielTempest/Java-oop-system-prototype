
package gui.testObject;

/**
 *
 * @author Dell
 */
public class CustomerControl {
    private boolean success;
    private String message;
        
    private Customer client;
    
    public CustomerControl(Customer client) {
        this.client = client;
    }
        
    public CustomerControl() {
        this.success = false;
        this.message = "Nothing";
    }
    
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    
    public void addClient() {
        
        System.out.println("Client added successfully!");
    }
    public void updateClient(){
        System.out.println("money"+ client.getTotal());
        System.out.println("Client updated successfully!");
    }
    public void deleteClient(){
        System.out.println("Client deleted successfully!");
    }
}
