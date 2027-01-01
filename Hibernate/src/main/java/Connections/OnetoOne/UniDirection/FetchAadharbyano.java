package Connections.OnetoOne.UniDirection;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Scanner;

public class FetchAadharbyano {
    public static void main(String[] args) {
        System.out.print("Enter aNo : ");
        long ano = new Scanner(System.in).nextLong();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("aadhar");
        EntityManager em = emf.createEntityManager();
        Aadhar aadhar = em.find(Aadhar.class,ano);
        if(aadhar!=null){
            System.out.println(aadhar);
        }else{
            System.out.println("Not Found");
        }
    }
}
