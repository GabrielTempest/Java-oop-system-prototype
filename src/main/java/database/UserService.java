package database;

import controller.objects.Admins;
import controller.objects.Customers;
import controller.objects.Transaction;
import controller.objects.User;
import java.sql.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class UserService extends DatabaseService {
    
    @Override
    protected String getTableName() {
        return "realestate_db.users";
    }
    
    public User login(String email, String password) throws SQLException {
    	
        String sql = "Select * from realestate_db.users where BINARY(email)= ? and BINARY(password)= ? limit 1";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, password);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractUserFromResultSet(rs);
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return null;
    }
    
    public boolean insertUser(User user) throws SQLException {
    	
        String sql = "INSERT INTO realestate_db.users (username, email, password, role, status, verifyCode) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            int generatedId = executeInsertWithGeneratedKey(
                sql,
                user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                user.getRole(),
                "Verified",
                user.getVerifyCode()
            );
            
            user.setUserID(generatedId);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateUser(User user) throws SQLException {
    	
        String sql = "UPDATE realestate_db.users SET username = ?, email = ?, password = ?, role = ?, status = ? WHERE ID = ?";
        
        int rowsAffected = executeUpdate(
            sql,
            user.getUsername(),
            user.getEmail(),
            user.getPassword(),
            user.getRole(),
            user.getStatus(),
            user.getUserID()
        );
        
        return rowsAffected > 0;
    }
    
    protected String generateVerificationCode() {
    	DecimalFormat df = new DecimalFormat("000000");
        Random ran = new Random();
        String code = df.format(ran.nextInt(1000000));  //  Random from 0 to 999999
        return code;
    }
    
    public boolean deleteUser(int userID) throws SQLException {
        String sql = "DELETE FROM realestate_db.users WHERE ID = ?";
        int rowsAffected = executeUpdate(sql, userID);
        return rowsAffected > 0;
    }
    
    public User getUserByID(int userID) throws SQLException {
        String sql = "SELECT * FROM realestate_db.users WHERE userID = ?";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            stmt.setInt(1, userID);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractUserFromResultSet(rs);
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return null;
    }
    
    public User getUserByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM realestate_db.users WHERE email = ?";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, email);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractUserFromResultSet(rs);
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return null;
    }
    
    public List<User> getAllUsers() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM realestate_db.users ORDER BY created_at DESC";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return users;
    }
    
    public List<User> getUsersByRole(String role) throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM realestate_db.users WHERE role = ? ORDER BY created_at DESC";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, role);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return users;
    }
    
    public boolean emailExists(String email) throws SQLException {
        return exists(getTableName(), "email", email);
    }
    
    public boolean userNameExists(String userName) throws SQLException {
        return exists(getTableName(), "username", userName);
    }
    
    public boolean updateUserStatus(int userID, String status) throws SQLException {
        String sql = "UPDATE realestate_db.users SET status = ? WHERE userID = ?";
        int rowsAffected = executeUpdate(sql, status, userID);
        return rowsAffected > 0;
    }
    
    public boolean updateUserStatus(String email, String verifyCode) throws SQLException {
    	
    	String sql = "SELECT COUNT(*) FROM realestate_db.users WHERE email = ? AND verifyCode = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, verifyCode);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                	
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
    
    public boolean updateVerifyCode(String oldVerifyCode, String newVerifyCode)throws SQLException {
    	
        String sql = "UPDATE realestate_db.users SET verifyCode = ? WHERE verifyCode = ?";
        int rowsAffected = executeUpdate(sql, newVerifyCode,oldVerifyCode);
        return rowsAffected > 0; 
    }
    
    public int getTotalUserCount() throws SQLException {
    	
        return getCount(getTableName());
        
    }
    
    private User extractUserFromResultSet(ResultSet rs) throws SQLException {
    	
    	String role = rs.getString("role");
    	User user;
        
    	switch (role.toLowerCase()) {
    	
        	case "admin" -> user = new Admins();
        	case "customer" -> user = new Customers();
        	default -> throw new SQLException("Unknown user role: " + role);
        
    	}
    	
        user.setUserID(rs.getInt("ID"));
        user.setUsername(rs.getString("username"));
        user.setEmail(rs.getString("email"));
        user.setPassword(rs.getString("password"));
        user.setRole(rs.getString("role"));
        user.setStatus(rs.getString("status"));
        user.setVerifyCode(rs.getString("verifyCode"));
        user.setCreatedAt(rs.getString("created_at"));
        user.setFullName(rs.getString("full_name"));
        
        return user;
    }
}