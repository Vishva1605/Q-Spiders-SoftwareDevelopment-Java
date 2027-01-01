package Connections.OnetoOne.UniDirection;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DeletePerson {
    public static void main(String[] args) {
        int id = 1;
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("aadhar");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        et.begin();
        Person person = em.find(Person.class,id);
        em.remove(person);
        et.commit();
        System.out.println("Done");
    }
}
