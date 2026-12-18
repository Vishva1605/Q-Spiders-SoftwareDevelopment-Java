package Basics;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

import java.util.List;

public class FetchAll {
    public static void main(String[] args) {
        //JPQL -> Jakarta Persistence Query Language
        // 1. it is object-oriented and platform independent and also database Independent.
        // 2. it is case-sensitive.
        // 3. query is written using entity class not using table.

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("select p from Product p");
        List<Product> list = query.getResultList();
        for(Product p : list){
            System.out.println(p);
        }
    }
}
