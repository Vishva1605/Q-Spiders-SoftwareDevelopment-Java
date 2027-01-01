package Vehicle;

import java.util.*;

public interface VehicleDAO {
    void addNewVehicleDetails(Vehicle v);
    List<Vehicle> displayAllVehicles();
    Vehicle searchVehicleById(int vehicleId);
    void updateVehicleDetailsUsingVehicleId(int vehicleId);
    void deleteAVechicleById(int vehicleId);
    List<Vehicle> searchVehiclesByName(String vehicleName);
    List<Vehicle> findVehiclesBasedOnPriceRange(double from, double to);
    List<Vehicle> displayVehiclesInAscendingOrderOfPrice();
    List<Vehicle> findVehiclesManufacturedAfterAGivenYear(int manufacturingYear);
    int countTheTotalNumberOfVehicles();
}
