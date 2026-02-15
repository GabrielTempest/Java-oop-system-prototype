package controller.objects;

import java.util.HashMap;
import java.util.Map;

public class Customers extends User{
	private double totalPurchase = 0;
	public Customers() {
		super();
		this.setRole("customer");
	}
	
	public Customers(String username, String email, String password, String status) {
		super(username, email, password, status);
		this.setRole("customer");
    }
	
	public Customers(String username, String email, String password) {
        super(username, email, password);
        this.setRole("customer");
    }
	
	public Customers(String username, String email) {
		this.username = username;
		this.email = email;
        this.setRole("customer");
    }
	
	public Customers(int userID, String username, String email, String password, String status) {
        super(userID,  username,  email,  password,  status); 
        this.setRole("customer");
    }
	
	public double getTotalPurchase() {
		return totalPurchase;
	}
	
	public void setTotalPurchase(double amount) {
		this.totalPurchase = amount;
	}
	
	@Override
    public Map<String, Object> getBasicInfo() {
        Map<String, Object> info = new HashMap<>();
        
        // Add all basic user information
        info.put("userID", getUserID());
        info.put("username", getUsername());
        info.put("email", getEmail());
        info.put("full namme", getFullName());
        info.put("password", getPassword()); // Consider if you want to expose this
        info.put("role", getRole());
        info.put("status", getStatus());
        info.put("isVerified", "Verified".equals(getStatus()));
        
        return info;
    }
}
