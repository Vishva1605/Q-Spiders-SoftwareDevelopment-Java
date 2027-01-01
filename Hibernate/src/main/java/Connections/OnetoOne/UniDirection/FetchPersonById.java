package Connections.OnetoOne.UniDirection;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Scanner;

public class FetchPersonById {
    public static void main(String[] args) {
        System.out.print("Enter Id : ");
        int id = new Scanner(System.in).nextInt();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("aadhar");
        EntityManager em = emf.createEntityManager();
        Person person = em.find(Person.class,id);
        if(person!=null){
            System.out.println(person);
        }else{
            System.out.println("Not Found");
        }
    }
}
