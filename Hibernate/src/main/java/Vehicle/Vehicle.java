package Vehicle;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Vehicle {
    @Id
    private int vehicleId;
    private String vehicleName;
    private String brand;
    private String model;
    private String fuelType;
    private double price;
    private String color;
    private int manufacturingYear;
    
    public Vehicle() {}

    public Vehicle(int vehicleId, String vehicleName, String brand, String model, String fuelType, double price, String color, int manufacturingYear) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
        this.price = price;
        this.color = color;
        this.manufacturingYear = manufacturingYear;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getManufacturingYear() {
        return manufacturingYear;
    }

    public void setManufacturingYear(int manufacturingYear) {
        this.manufacturingYear = manufacturingYear;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleId=" + vehicleId +
                ", vehicleName='" + vehicleName + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", price=" + price +
                ", color='" + color + '\'' +
                ", manufacturingYear=" + manufacturingYear +
                '}';
    }
}
