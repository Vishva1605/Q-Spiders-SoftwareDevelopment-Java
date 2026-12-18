package Basics;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UpdateById {
    public static void main(String[] args) {
        int id = 1;
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Product product = em.find(Product.class,id);
        et.begin();
        if(product!=null){
            product.setPrice(50000);
            product.setRating(4.7);
            em.merge(product);
            et.commit();
            System.out.println("Product Updated");
        }else{
            et.rollback();
            System.out.println("Unable to Update Product");
        }
    }
}
