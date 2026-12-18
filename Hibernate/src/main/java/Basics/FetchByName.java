package Basics;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class FetchByName {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("select p from Product p where p.name='mobile'");
        Object obj = query.getSingleResult();
        System.out.println(obj);
    }
}
