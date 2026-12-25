package Basics;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

import java.util.List;
import java.util.Scanner;

public class FetchByPriceUsingNamedParameter {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter Price From : ");
        double p1 = sc.nextDouble();sc.nextLine();
        System.out.print("Enter Price To  : ");
        double p2 = sc.nextDouble();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT p FROM Product p WHERE p.price BETWEEN ?1 AND ?2").setParameter(1,p1).setParameter(2,p2);
        List<Product> list = query.getResultList();
        for(Product p : list){
            System.out.println(p);
        }
    }
}
