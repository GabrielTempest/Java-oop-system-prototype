package controller.objects;

import java.util.HashMap;
import java.util.Map;

public class Admins extends User{
	public Admins() {
		super();
		this.setRole("admin");
	}
	
	public Admins(String username, String email, String password, String status) {
		super(username, email, password, status);
		this.setRole("admin");
    }
	
	public Admins(String username, String email, String password) {
        super(username, email, password);
        this.setRole("admin");
    }
	
	public Admins(int userID, String username, String email, String password, String status) {
        super(userID,  username,  email,  password,  status); 
        this.setRole("admin");
    }
	
	@Override
    public Map<String, Object> getBasicInfo() {
        Map<String, Object> info = new HashMap<>();
        
        // Add all basic user information
        info.put("userID", getUserID());
        info.put("username", getUsername());
        info.put("email", getEmail());
        info.put("full namme", getFullName());
        info.put("password", getPassword());
        info.put("role", getRole());
        info.put("status", getStatus());
        info.put("isVerified", "Verified".equals(getStatus()));
        
        return info;
    }
}
