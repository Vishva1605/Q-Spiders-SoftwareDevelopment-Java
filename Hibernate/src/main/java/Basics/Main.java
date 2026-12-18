package Basics;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("dev"); // used to create a connection with DB
        EntityManager em = factory.createEntityManager(); // Used to interact with the DB
        EntityTransaction et = em.getTransaction();
        Product p = new Product();
        p.setId(1);
        p.setName("mobile");
        p.setBrand("samsung");
        p.setPrice(60_000);
        p.setRating(4.3);
        et.begin();
        em.persist(p);
        et.commit();
        System.out.println("Data Saved");
        factory.close();
    }
}
