package Connections.OnetoOne.UniDirection;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UpdateAadhar {
    public static void main(String[] args) {
        long ano = 292061098983l;
        String address = "Coimbatore";
        long phone = 9090909090l;
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("aadhar");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        et.begin();
        Aadhar aadhar = em.find(Aadhar.class,ano);
        aadhar.setAddress(address);
        aadhar.setPhone(phone);
        em.merge(aadhar);
        et.commit();
        System.out.println("Done");
    }
}
