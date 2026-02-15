package controller.objects;

import java.util.Date;

public class Transaction {
    private int transactionID;
    private int customerID;
    private String propertyID;
    private Date transactionDate;
    private double purchasePrice;
    private String paymentMethod;
    private String status;
    private String createdAt;

    // Default constructor
    public Transaction() {
    }

    // Constructor for creating new transaction (without ID)
    public Transaction(int customerID, String propertyID, double purchasePrice, String paymentMethod) {
    	
        this.customerID = customerID;
        this.propertyID = propertyID;
        this.purchasePrice = purchasePrice;
        this.paymentMethod = paymentMethod;
        this.status = ""; 
        this.transactionDate = new Date(); 
    }

    // Full constructor (for database retrieval)
    public Transaction(int transactionID, int customerID, String propertyID, Date transactionDate, double purchasePrice, String paymentMethod, String status) {
        this.transactionID = transactionID;
        this.customerID = customerID;
        this.propertyID = propertyID;
        this.transactionDate = transactionDate;
        this.purchasePrice = purchasePrice;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    // Getters and Setters
    public int getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(int transactionID) {
        this.transactionID = transactionID;
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getPropertyID() {
        return propertyID;
    }

    public void setPropertyID(String string) {
        this.propertyID = string;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    // Business logic methods
    public boolean isPending() {
        return "pending".equalsIgnoreCase(status);
    }

    public boolean isCompleted() {
        return "completed".equalsIgnoreCase(status);
    }

    public boolean isCancelled() {
        return "cancelled".equalsIgnoreCase(status);
    }

    public void markAsCompleted() {
        this.status = "completed";
        this.transactionDate = new Date(); // Update to completion date
    }

    public void markAsCancelled() {
        this.status = "cancelled";
    }
    
    // Constants for payment methods
    public static final String PAYMENT_CASH = "cash";
    public static final String PAYMENT_BANK_TRANSFER = "bank_transfer";
    public static final String PAYMENT_CREDIT_CARD = "credit_card";

    // Constants for transaction statuses
    public static final String STATUS_PENDING = "pending";
    public static final String STATUS_COMPLETED = "completed";
    public static final String STATUS_CANCELLED = "cancelled";

    // Factory methods for common transaction types
    public static Transaction createCashTransaction(int customerID, String propertyID, double price) {
        Transaction transaction = new Transaction(customerID, propertyID, price, PAYMENT_CASH);
        transaction.setStatus(STATUS_PENDING);
        return transaction;
    }

    public static Transaction createBankTransaction(int customerID, String propertyID, double price) {
        Transaction transaction = new Transaction(customerID, propertyID, price, PAYMENT_BANK_TRANSFER);
        transaction.setStatus(STATUS_PENDING);
        return transaction;
    }
    
    public static Transaction createCreditTransaction(int customerID, String propertyID, double price) {
        Transaction transaction = new Transaction(customerID, propertyID, price, PAYMENT_CREDIT_CARD);
        transaction.setStatus(STATUS_PENDING);
        return transaction;
    }
}
