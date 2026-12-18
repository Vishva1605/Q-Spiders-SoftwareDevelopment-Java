package Basics;

import jakarta.persistence.*;
import org.hibernate.Transaction;

public class DeleteById {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        et.begin();
        Product p = em.find(Product.class,1);
        if(p!=null){
            em.remove(Product.class);
            et.commit();
        }else{
            et.rollback();
            System.out.println("Data Not Found");
        }
    }
}
