package Basics;
import jakarta.persistence.*;

import java.util.List;
import java.util.Scanner;

public class FetchByNameFromUser {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter your Name : ");
        String name = sc.nextLine();
        if(name.isEmpty()){
            System.out.println("Name not be null");
            return;
        }
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        // Named Parameter
        Query query = em.createQuery("SELECT p FROM Product p WHERE p.name LIKE :name").setParameter("name","%"+name+"%");
        List<Product> list = query.getResultList();
        for(Product p : list){
            System.out.println(p);
        }
    }
}
