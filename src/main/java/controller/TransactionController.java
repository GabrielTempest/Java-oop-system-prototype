package controller;

import controller.objects.Transaction;
import database.TransactionService;
import java.sql.SQLException;
import java.util.List;

/**
 * Controller class for Transaction operations
 * Handles transaction-specific business logic and coordinates between GUI and TransactionService
 */
public class TransactionController extends BaseController {
    
    private TransactionService transactionService;
    private PropertyController propertyController;
    
    public TransactionController() {
        this.transactionService = new TransactionService();
        this.propertyController = new PropertyController();
    }
    
    
    protected String getControllerName() {
        return "TransactionController";
    }
    
    /**
     * Creates a new transaction (purchase request)
     */
    public boolean createTransaction(int customerID, String propertyID, double purchasePrice, String paymentMethod) {
        try {
            // Validate inputs
            if (!isPositiveNumber(purchasePrice)) {
                showError("Purchase price must be greater than 0");
                return false;
            }
            
            if (!isValidString(paymentMethod)) {
                showError("Please select a payment method");
                return false;
            }
            
            // Check if property is available
            if (!propertyController.isPropertyAvailable(propertyID)) {
                showError("This property is no longer available");
                return false;
            }
            
            // Create transaction
            Transaction transaction = new Transaction();
            transaction.setCustomerID(customerID);
            transaction.setPropertyID(propertyID);
            transaction.setPurchasePrice(purchasePrice);
            transaction.setPaymentMethod(paymentMethod);
            transaction.setStatus("Pending");
            
            boolean success = transactionService.insertTransaction(transaction);
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "creating transaction");
            return false;
        }
    }
    
    /**
     * Gets all transactions
     */
    public List<Transaction> getAllTransactions() {
        try {
            logOperation("Fetching all transactions");
            return transactionService.getAllTransactions();
        } catch (SQLException e) {
            handleSQLException(e, "fetching all transactions");
            return null;
        }
    }
      
    /**
     * Gets transaction by ID
     */
    public Transaction getTransactionByID(int transactionID) {
        try {
            return transactionService.getTransactionByID(transactionID);
        } catch (SQLException e) {
            handleSQLException(e, "fetching transaction by ID");
            return null;
        }
    }
    
    /**
     * Completes a transaction (Admin only)
     */
    public boolean completeTransaction(int transactionID) {
        try {
            if (!showConfirmation("Are you sure you want to mark this transaction as completed? The property will be marked as SOLD.")) {
                return false;
            }
            
            boolean success = transactionService.completeTransaction(transactionID);
            
            if (success) {
                showSuccess("Transaction completed successfully! Property marked as SOLD.");
                logOperation("Transaction completed: ID " + transactionID);
            } else {
                showError("Failed to complete transaction");
            }
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "completing transaction");
            return false;
        }
    }
    
    /**
     * Cancels a transaction
     */
    public boolean cancelTransaction(int transactionID, String reason) {
        try {
            if (!isValidString(reason)) {
                showError("Please provide a reason for cancellation");
                return false;
            }
            
            if (!showConfirmation("Are you sure you want to cancel this transaction?")) {
                return false;
            }
            
            boolean success = transactionService.cancelTransaction(transactionID, reason);
            
            if (success) {
                showSuccess("Transaction cancelled");
                logOperation("Transaction cancelled: ID " + transactionID);
            } else {
                showError("Failed to cancel transaction");
            }
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "cancelling transaction");
            return false;
        }
    }
    
    /**
     * Updates transaction
     */
    public boolean updateTransaction(Transaction transaction) {
        try {
            boolean success = transactionService.updateTransaction(transaction);
            
            if (success) {
                showSuccess("Transaction updated successfully");
                logOperation("Transaction updated: ID " + transaction.getTransactionID());
            } else {
                showError("Failed to update transaction");
            }
            
            return success;
            
        } catch (SQLException e) {
            handleSQLException(e, "updating transaction");
            return false;
        }
    }
}
