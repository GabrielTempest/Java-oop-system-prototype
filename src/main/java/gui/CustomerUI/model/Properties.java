package gui.CustomerUI.model;


public class Properties {
    private String id;
    private String title;
    private String address;
    private String area;
    private double price;
    private String avaiable;
    private String type;
    
    // Constructor
    public Properties(String title, String area, String address, double price, String avaiable, String type) {
        
        this.title = title;
        this.area = area;
        this.address = address;
        this.price = price;
        this.avaiable = avaiable;
        this.type = type;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getArea() { return area; }
    public String getAddress() { return address; }
    public double getPrice() { return price; }
    public String getAvaiable() { return avaiable; }
    public String getType() { return type; }
    
    public void setTitle(String name) { this.title = name; }
    public void setArea(String area) { this.area = area; }
    public void setAddress(String address) { this.address = address; }
    public void setPrice(double price) { this.price = price; }
    public void setAvaiable(String avaiable) { this.avaiable = avaiable; }
    public void setType(String type) { this.type = type; }
}
