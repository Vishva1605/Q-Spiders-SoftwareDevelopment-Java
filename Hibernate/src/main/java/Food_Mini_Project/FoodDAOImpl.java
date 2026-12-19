package Food_Mini_Project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

import java.util.List;

public class FoodDAOImpl implements FoodDAO{

    @Override
    public List<Foodie> displayAllRecords() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("foodie");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT f FROM Foodie f");
        return query.getResultList();
    }

    @Override
    public List<String> displayOnlyFoodNames() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("foodie");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT f.foodName FROM Foodie f");
        return query.getResultList();
    }

    @Override
    public List<Foodie> displayVegFoods() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("foodie");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT f FROM Foodie f WHERE f.category = 'Veg'");
        return query.getResultList();
    }

    @Override
    public List<Foodie> displayFoodsGreaterThan200() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("foodie");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT f FROM Foodie f WHERE f.price>200");
        return query.getResultList();
    }

    @Override
    public List<Foodie> displayFoodsCurrentlyAvailable() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("foodie");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT f FROM Foodie f WHERE f.availability = true");
        return query.getResultList();
    }

    @Override
    public List<Foodie> displayFoodsQuantityLessThan10() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("foodie");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT f FROM Foodie f WHERE f.quantity<10");
        return query.getResultList();
    }

    @Override
    public List<Foodie> displayFoodsRatingOver4() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("foodie");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT f FROM Foodie f WHERE f.rating>4.0");
        return query.getResultList();
    }

    @Override
    public List<Foodie> displayFoodByRestaurant(String restaurantName) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("foodie");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT f FROM Foodie f WHERE f.restaurantName = :restaurantName").setParameter("restaurantName",restaurantName);
        return query.getResultList();
    }

    @Override
    public List<Foodie> displayFoodsBetween100And300() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("foodie");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT f FROM Foodie f WHERE f.price BETWEEN 100 AND 300");
        return query.getResultList();
    }
}
