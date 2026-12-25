package Connections.OnetoOne;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jdk.jshell.PersistentSnippet;

public class UpdatePerson {
    public static void main(String[] args) {
        int id = 1;
        String name = "suresh";
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("aadhar");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        et.begin();
        Person person = em.find(Person.class,id);
        person.setName(name);
        person.getAadhar().setFatherName("Srinivasan");
        em.merge(person);
        et.commit();
        System.out.println("Done");
    }
}
