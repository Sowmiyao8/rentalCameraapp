package pkg1;
public class Camera {
    private int id;
    private String brand;
    private String model;
    private double pricePerDay;
    private String status;   
    private String owner;   

    public Camera(int id, String brand, String model, double pricePerDay, String owner) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.status = "Available";
        this.owner = owner;
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPricePerDay() { return pricePerDay; }
    public String getStatus() { return status; }
    public String getOwner() { return owner; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("%-10d %-12s %-12s %-12.1f %-10s",
                id, brand, model, pricePerDay, status);
    }
}
