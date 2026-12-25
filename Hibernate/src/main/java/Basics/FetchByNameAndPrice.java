package Basics;

import jakarta.persistence.*;

import java.util.List;

public class FetchByNameAndPrice {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT p.name,p.price FROM Product p");
        List<Object[]> list = query.getResultList();
        for(Object[] p : list){
            System.out.println(p[0]+"||"+p[1]);
        }
    }
}
//{[name,price],[name,price],[name,price]}