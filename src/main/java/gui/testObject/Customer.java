package gui.testObject;


public class Customer {
    private String id;
    private String name;
    private String email;
    private String date;
    private double total;
    
    // Constructor
    public Customer(String id, String name, String email, String date, double total) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.date = date;
        this.total = total;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDate() { return date; }
    public double getTotal() { return total; }
    
    public void setId(String id) { this.name = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setDate(double total) { this.total = total; }
    public void setDate(String date) { this.date = date; }
}
