package Connections.OnetoOne.UniDirection;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DeleteAadhar {
    public static void main(String[] args) {
        long ano = 292061098983l;
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("aadhar");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        et.begin();
        Aadhar aadhar = em.find(Aadhar.class,ano);
        em.remove(aadhar);
        et.commit();
        System.out.println("Done");
    }
}
