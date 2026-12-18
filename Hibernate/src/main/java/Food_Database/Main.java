package Food_Database;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        delete(1);
    }
    public static void insert(int foodId, String foodName, String category, double price, int quantity, String restaurantName, double rating, boolean availability, String city){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("food");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Food food = new Food();
        food.setFoodId(foodId);
        food.setFoodName(foodName);
        food.setCategory(category);
        food.setPrice(price);
        food.setQuantity(quantity);
        food.setRestaurantName(restaurantName);
        food.setRating(rating);
        food.setAvailability(availability);
        food.setCity(city);
        et.begin();
        em.persist(food);
        et.commit();
        System.out.println("Food Inserted");
        em.close();
        emf.close();
    }
    public static void delete(int id){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("food");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Food food = em.find(Food.class,id);
        et.begin();
        if(food!=null){
            em.remove(food);
            et.commit();
            System.out.println("Food Deleted");
        }else{
            et.rollback();
            System.out.println("Id Not Found");
        }
        em.close();
        emf.close();
    }
    public static void find(int id){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("food");
        EntityManager em = emf.createEntityManager();
        Food food = em.find(Food.class,id);
        if(food!=null) System.out.println("Found : "+food);
        else System.out.println("Not Found");
        em.close();
        emf.close();
    }
}
