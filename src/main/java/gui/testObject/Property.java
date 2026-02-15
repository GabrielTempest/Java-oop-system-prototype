
package gui.testObject;

public class Property {
    private String id;
    private String title;
    private String address;
    private String area;
    private double price;
    private String avaiable;
    
    // Constructor
    public Property(String id, String title, String area, String address, double price, String avaiable) {
        this.id = id;
        this.title = title;
        this.area = area;
        this.address = address;
        this.price = price;
        this.avaiable = avaiable;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getArea() { return area; }
    public String getAddress() { return address; }
    public double getPrice() { return price; }
    public String getAvaiable() { return avaiable; }
    
    public void setTitle(String name) { this.title = name; }
    public void setArea(String area) { this.area = area; }
    public void setAddress(String address) { this.address = address; }
    public void setPrice(double price) { this.price = price; }
    public void setAvaiable(String avaiable) { this.avaiable = avaiable; }
}