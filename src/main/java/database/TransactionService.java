package database;

import controller.objects.Transaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionService extends DatabaseService {
    
    private PropertyService propertyService;
    
    public TransactionService() {
        super();
        this.propertyService = new PropertyService();
    }
    
    @Override
    protected String getTableName() {
        return "realestate_db.transactions";
    }
    
    public boolean insertTransaction(Transaction transaction) throws SQLException {
        String sql = "INSERT INTO realestate_db.transactions (customer_ID, property_ID, transaction_Date, amount, status, payment_method) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            int generatedId = executeInsertWithGeneratedKey(
                sql,
                transaction.getCustomerID(),
                transaction.getPropertyID(),
                getCurrentTimestamp(),
                transaction.getPurchasePrice(),
                transaction.getStatus(),
                transaction.getPaymentMethod()
            );
            
            transaction.setTransactionID(generatedId);
            propertyService.updatePropertyStatus(transaction.getPropertyID(), "Reserved");
            
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateTransaction(Transaction transaction) throws SQLException {
        String sql = "UPDATE realestate_db.transactions SET customer_ID = ?, property_ID = ?, amount = ?, payment_Method = ?, status = ? WHERE ID = ?";
        
        int rowsAffected = executeUpdate(
            sql,
            transaction.getCustomerID(),
            transaction.getPropertyID(),
            transaction.getPurchasePrice(),
            transaction.getPaymentMethod(),
            transaction.getStatus(),
            transaction.getTransactionID()
        );
        
        return rowsAffected > 0;
    }
    
    public boolean deleteTransaction(int transactionID) throws SQLException {
        String sql = "DELETE FROM realestate_db.transactions WHERE ID = ?";
        int rowsAffected = executeUpdate(sql, transactionID);
        return rowsAffected > 0;
    }
    
    public Transaction getTransactionByID(int transactionID) throws SQLException {
        String sql = "SELECT * FROM realestate_db.transactions WHERE ID = ?";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            stmt.setInt(1, transactionID);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractTransactionFromResultSet(rs);
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return null;
    }
    
    public List<Transaction> getAllTransactions() throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM realestate_db.transactions ORDER BY transaction_date DESC";
        ResultSet rs = null;
        PreparedStatement stmt = null;
        
        try {
            stmt = connection.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } finally {
            closeResultSet(rs);
            closeStatement(stmt);
        }
        
        return transactions;
    }
    
    public boolean completeTransaction(int transactionID) throws SQLException {
        Transaction transaction = getTransactionByID(transactionID);
        if (transaction == null) {
            return false;
        }
        
        String sql = "UPDATE realestate_db.transactions SET status = 'Completed' WHERE transactionID = ?";
        int rowsAffected = executeUpdate(sql, transactionID);
        
        if (rowsAffected > 0) {
            propertyService.updatePropertyStatus(transaction.getPropertyID(), "Sold");
            return true;
        }
        return false;
    }
    
    public boolean cancelTransaction(int transactionID, String reason) throws SQLException {
        Transaction transaction = getTransactionByID(transactionID);
        if (transaction == null) {
            return false;
        }
        
        String sql = "UPDATE realestate_db.transactions SET status = 'Cancelled', notes = ? WHERE transactionID = ?";
        int rowsAffected = executeUpdate(sql, reason, transactionID);
        
        if (rowsAffected > 0) {
            propertyService.updatePropertyStatus(transaction.getPropertyID(), "Available");
            return true;
        }
        return false;
    }
    
    
    private Transaction extractTransactionFromResultSet(ResultSet rs) throws SQLException {
        Transaction transaction = new Transaction();
        transaction.setTransactionID(rs.getInt("ID"));
        transaction.setCustomerID(rs.getInt("customer_ID"));
        transaction.setPropertyID(rs.getString("property_ID"));
        transaction.setTransactionDate(rs.getDate("transaction_Date"));
        transaction.setPurchasePrice(rs.getDouble("amount"));
        transaction.setPaymentMethod(rs.getString("payment_Method"));
        transaction.setStatus(rs.getString("status"));
        return transaction;
    }
}