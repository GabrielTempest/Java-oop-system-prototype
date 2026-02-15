package database;

import controller.objects.Property;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PropertyService extends DatabaseService {
    
    @Override
    protected String getTableName() {
        return "realestate_db.properties";
    }
    
    public boolean insertProperty(Property property) throws SQLException {
        String sql = "INSERT INTO realestate_db.properties (title, address, area, price, status, created_date, description) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try {
            int generatedId = executeInsertWithGeneratedKey(
                sql,
                property.getTitle(),
                property.getAddress(),
                property.getSize(),
                property.getPrice(),
                property.getStatus(),
                getCurrentTimestamp(),
                property.getDescription()          
            );
            
            String propertyId = String.format("PROP%03d", generatedId);
            property.setPropertyID(propertyId);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateProperty(Property property) throws SQLException {
        String sql = "UPDATE realestate_db.properties SET title = ?, address = ?, area = ?, price = ?, status = ?, description = ? WHERE ID = ?";
        
        int rowsAffected = executeUpdate(
            sql,
            property.getTitle(),
            property.getAddress(),
            property.getSize(),
            property.getPrice(),
            property.getStatus(),
            property.getDescription(),
            property.getPropertyID()
        );
        
        return rowsAffected > 0;
    }
    
    public boolean deleteProperty(int propertyID) throws SQLException {
        String sql = "DELETE FROM realestate_db.properties WHERE ID = ?";
        int rowsAffected = executeUpdate(sql, propertyID);
        return rowsAffected > 0;
    }
    
    public Property getPropertyByID(int propertyID) throws SQLException {
        String sql = "SELECT * FROM realestate_db.properties WHERE ID = ?";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            stmt.setInt(1, propertyID);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractPropertyFromResultSet(rs);
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return null;
    }
    
    public List<Property> getAllProperties() throws SQLException {
        List<Property> properties = new ArrayList<>();
        String sql = "SELECT * FROM realestate_db.properties ORDER BY created_date DESC";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                properties.add(extractPropertyFromResultSet(rs));
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return properties;
    }
    
    public List<Property> getAvailableProperties() throws SQLException {
        List<Property> properties = new ArrayList<>();
        String sql = "SELECT * FROM realestate_db.properties WHERE status = 'Available' ORDER BY created_date DESC";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                properties.add(extractPropertyFromResultSet(rs));
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return properties;
    }
    
    public List<Property> getPropertiesByStatus(String status) throws SQLException {
        List<Property> properties = new ArrayList<>();
        String sql = "SELECT * FROM realestate_db.properties WHERE status = ? ORDER BY created_date DESC";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, status);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                properties.add(extractPropertyFromResultSet(rs));
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return properties;
    }
    
    
    public boolean updatePropertyStatus(String string, String status) throws SQLException {
        String sql = "UPDATE realestate_db.properties SET status = ? WHERE ID = ?";
        int rowsAffected = executeUpdate(sql, status, string);
        return rowsAffected > 0;
    }
    
    public boolean isPropertyAvailable(String propertyID) throws SQLException {
        String sql = "SELECT status FROM realestate_db.properties WHERE ID = ?";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, propertyID);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return "Available".equals(rs.getString("status"));
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return false;
    }
    
    public int getTotalCount() throws SQLException {
        return getCount(getTableName());
    }
    
    public int getPropertyCountByStatus(String status) throws SQLException {
        String sql = "SELECT COUNT(*) FROM realestate_db.properties WHERE status = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, status);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
    
    private Property extractPropertyFromResultSet(ResultSet rs) throws SQLException {
        Property property = new Property();
        property.setPropertyID(rs.getString("ID"));
        property.setTitle(rs.getString("title"));
        property.setAddress(rs.getString("address"));
        property.setSize(rs.getDouble("area"));
        property.setPrice(rs.getDouble("price"));
        property.setStatus(rs.getString("status"));
        property.setDescription(rs.getString("description"));
        property.setCreatedAt(rs.getString("created_date"));
        return property;
    }
}
