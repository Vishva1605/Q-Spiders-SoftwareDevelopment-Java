package Basics;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FindById {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
//        System.out.println(emf);
//        System.out.println(em);
        Object obj = em.find(Product.class,3);
        if(obj!=null){
            System.out.println(obj);
        }else{
            System.out.println("Id Not Found");
        }
    }
}
