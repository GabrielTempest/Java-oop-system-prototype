package controller.objects;

public class Property {
    private String propertyID;
    private String title;
    private String address;
    private double size;
    private double price;
    private String status;
    private String description;
    private String createdAt;

    // Default constructor
    public Property() {
    }

    // Constructor for creating new property (without ID)
    public Property(String title, String address, double size, 
                   double price, String description) {
        this.title = title;
        this.address = address;
        this.size = size;
        this.price = price;
        this.status = "available"; 
        this.description = description;
    }

    // Full constructor (for database retrieval)
    public Property(String propertyID, String title, String address, 
                   double size, double price, String status, String description) {
        this.propertyID = propertyID;
        this.title = title;
        this.address = address;
        this.size = size;
        this.price = price;
        this.status = status;
        this.description = description;
    }

    // Getters and Setters
    public String getPropertyID() {
        return propertyID;
    }

    public void setPropertyID(String Id) {
        this.propertyID = Id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    // Business logic methods
    public boolean isAvailable() {
        return "available".equalsIgnoreCase(status);
    }

    public boolean isSold() {
        return "sold".equalsIgnoreCase(status);
    }

    public boolean isRented() {
        return "rented".equalsIgnoreCase(status);
    }


    public void markAsSold() {
        this.status = "sold";
    }

    public void markAsRented() {
        this.status = "rented";
    }



}
