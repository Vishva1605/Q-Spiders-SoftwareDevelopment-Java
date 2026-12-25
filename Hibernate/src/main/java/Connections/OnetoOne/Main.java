package Connections.OnetoOne;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.hibernate.Transaction;

public class Main {
    public static void main(String[] args) {
        Person p = new Person();
        Aadhar a = new Aadhar();
        p.setId(1);
        p.setName("ramesh");
        p.setAge(21);
        p.setGender("Male");
        p.setAadhar(a);
        a.setAno(292061098983l);
        a.setFatherName("HariHaran");
        a.setDob("16-05-2005");
        a.setPhone(6380651123l);
        a.setAddress("Chennai");

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("aadhar");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(a);
        em.persist(p);
        et.commit();
        System.out.println("Done");
    }
}
