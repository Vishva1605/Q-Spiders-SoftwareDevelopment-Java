package Basics;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

import java.util.List;
import java.util.Scanner;

public class FetchByRatingUsingPositionalParameter {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
//        System.out.print("Enter Rating : ");
//        double rating = sc.nextDouble();
//        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
//        EntityManager em = emf.createEntityManager();
//        Query query = em.createQuery("SELECT p FROM Product p WHERE p.rating = ?1").setParameter(1,rating);
//        Product p = (Product) query.getSingleResult();
//        System.out.println(p);

        System.out.print("Enter Rating From : ");
        double rating1 = sc.nextDouble();sc.nextLine();
        System.out.print("Enter Rating To : ");
        double rating2 = sc.nextDouble();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT p FROM Product p WHERE p.rating BETWEEN ?1 AND ?2");
        query.setParameter(1,rating1);
        query.setParameter(2,rating2);
        List<Product> list = query.getResultList();
        for(Product p : list){
            System.out.println(p);
        }
    }
}
