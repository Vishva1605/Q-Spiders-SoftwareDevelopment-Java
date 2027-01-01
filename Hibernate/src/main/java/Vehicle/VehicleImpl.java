package Vehicle;

import jakarta.persistence.*;

import java.util.List;
import java.util.Scanner;

public class VehicleImpl implements VehicleDAO {

    @Override
    public void addNewVehicleDetails(Vehicle v) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            em.persist(v);
            et.commit();
            System.out.println("Insert Successful");
        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    public List<Vehicle> displayAllVehicles() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehicle> query = em.createQuery("SELECT v FROM Vehicle v", Vehicle.class);
            return query.getResultList();
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    public Vehicle searchVehicleById(int vehicleId) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Vehicle.class, vehicleId);
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    public void updateVehicleDetailsUsingVehicleId(int vehicleId) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            Vehicle vehicle = em.find(Vehicle.class, vehicleId);
            if (vehicle == null) {
                System.out.println("Id Not Found");
                return;
            }

            Scanner sc = new Scanner(System.in);
            System.out.println("Menu:\n---------------------------\n1.vehicleName\n2.brand\n3.model\n4.fuelType\n5.price\n6.color\n7.manufacturingYear");
            System.out.print("How many of them you want to change? : ");
            int num = sc.nextInt();
            if (num <= 0) {
                System.out.println("Invalid Input");
                return;
            }
            int[] nums = new int[num];
            System.out.println("What are those enter the numbers u want to change : ");
            for (int i = 0; i < nums.length; i++) {
                nums[i] = sc.nextInt();
                if (nums[i] < 1 || nums[i] > 7) {
                    System.out.println("Invalid Input");
                    i--;
                }
            }
            sc.nextLine();

            et.begin();
            for (int choice : nums) {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter New VehicleName : ");
                        String vehicleName = sc.nextLine();
                        vehicle.setVehicleName(vehicleName);
                    }
                    case 2 -> {
                        System.out.print("Enter New Brand : ");
                        String brand = sc.nextLine();
                        vehicle.setBrand(brand);
                    }
                    case 3 -> {
                        System.out.print("Enter New Model : ");
                        String model = sc.nextLine();
                        vehicle.setModel(model);
                    }
                    case 4 -> {
                        System.out.print("Enter New FuelType : ");
                        String fuelType = sc.nextLine();
                        vehicle.setFuelType(fuelType);
                    }
                    case 5 -> {
                        System.out.print("Enter New Price : ");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        vehicle.setPrice(price);
                    }
                    case 6 -> {
                        System.out.print("Enter New Color : ");
                        String color = sc.nextLine();
                        vehicle.setColor(color);
                    }
                    case 7 -> {
                        System.out.print("Enter New ManufacturingYear : ");
                        int manufacturingYear = sc.nextInt();
                        sc.nextLine();
                        vehicle.setManufacturingYear(manufacturingYear);
                    }
                }
            }
            et.commit();
            System.out.println("Update Successful");
        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    public void deleteAVechicleById(int vehicleId) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try {
            Vehicle v = em.find(Vehicle.class, vehicleId);
            if (v != null) {
                et.begin();
                em.remove(v);
                et.commit();
                System.out.println("Deleted");
            } else {
                System.out.println("Id not found");
            }
        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    public List<Vehicle> searchVehiclesByName(String vehicleName) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehicle> query = em.createQuery("SELECT v FROM Vehicle v WHERE v.vehicleName LIKE ?1", Vehicle.class)
                    .setParameter(1, "%" + vehicleName + "%");
            return query.getResultList();
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    public List<Vehicle> findVehiclesBasedOnPriceRange(double from, double to) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehicle> query = em.createQuery("SELECT v FROM Vehicle v WHERE v.price BETWEEN ?1 AND ?2", Vehicle.class)
                    .setParameter(1, from)
                    .setParameter(2, to);
            return query.getResultList();
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    public List<Vehicle> displayVehiclesInAscendingOrderOfPrice() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehicle> query = em.createQuery("SELECT v FROM Vehicle v ORDER BY v.price ASC", Vehicle.class);
            return query.getResultList();
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    public List<Vehicle> findVehiclesManufacturedAfterAGivenYear(int manufacturingYear) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehicle> query = em.createQuery("SELECT v FROM Vehicle v WHERE v.manufacturingYear > ?1", Vehicle.class)
                    .setParameter(1, manufacturingYear);
            return query.getResultList();
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    public int countTheTotalNumberOfVehicles() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehicle");
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery("SELECT COUNT(v) FROM Vehicle v", Long.class);
            return Math.toIntExact(query.getSingleResult());
        } finally {
            em.close();
            emf.close();
        }
    }
}
