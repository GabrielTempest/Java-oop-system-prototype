package controller.objects;

import java.util.Map;

public abstract class User {
	protected int userID;
	protected String username;
	protected String full_name;
	protected String email;
	protected String password;
    private String role;
    protected String status;
    protected String verifyCode;
    protected String createdAt;

    // Default constructor
    public User() {
    }

   
    public User(String username, String email, String password, String status) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.status = status;
    }
    
    public User(int userID, String username, String email, String password, String status) {
        this.userID = userID;
        this.username = username;
        this.email = email;
        this.password = password;
        this.status = status; 
        
    }
    
    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }
    // Getters and Setters
    public int getUserID() {
        return userID;
    }
    
    public abstract Map<String, Object> getBasicInfo();	
    	
    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    
    public void setFullName(String full_name) {
        this.full_name = full_name;
    }
    
    public String getFullName() {
    	return full_name;
    }
    
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getVerifyCode() {
    	return verifyCode;
    }
    
    public void setVerifyCode(String code) {
    	this.verifyCode = code;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(this.role);
    }
    
  
}
