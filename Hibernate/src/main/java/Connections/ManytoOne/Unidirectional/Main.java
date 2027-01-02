package Connections.ManytoOne.Unidirectional;

import jakarta.persistence.*;
import jdk.jfr.Percentage;

public class Main {
    public static void main(String[] args) {
//        insertPassangersInFlight();
//        addPassanger(1);
        fetchAllPassangers();
    }
    static void insertPassangersInFlight(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("many2OneOne");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Flight flight = new Flight();
            flight.setName("AirIndia");
            flight.setDeparture("Chennai");
            flight.setDestination("Mumbai");
            flight.setCapacity(60);

            Passanger p1 = new Passanger();
            p1.setName("ramesh");
            p1.setGender("Male");
            p1.setNationality("India");
            p1.setPhone(9894342958l);
            p1.setFlight(flight);

            Passanger p2 = new Passanger();
            p2.setName("ramesh");
            p2.setGender("Male");
            p2.setNationality("India");
            p2.setPhone(9894342958l);
            p2.setFlight(flight);

            Passanger p3 = new Passanger();
            p3.setName("ramesh");
            p3.setGender("Male");
            p3.setNationality("India");
            p3.setPhone(9894342958l);
            p3.setFlight(flight);

            em.persist(flight);
            em.persist(p1);
            em.persist(p2);
            em.persist(p3);

            et.commit();
            System.out.println("Inserted Successfully");

        }catch (Exception e){
            if(et.isActive()){
                et.rollback();
            }
            e.printStackTrace();
        }
    }
    static void addPassanger(int flightId){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("many2OneOne");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Flight flight = em.find(Flight.class,flightId);
            if(flight!=null){
                Passanger p = new Passanger();
                p.setName("suresh");
                p.setGender("Female");
                p.setNationality("Pakistan");
                p.setPhone(1234567890l);
                p.setFlight(flight);

                em.persist(p);
                et.commit();
                System.out.println("passanger added successfully");
            }else{
                System.out.println("Flight Id Not Found");
            }
        } catch (Exception e) {
            if(et.isActive()){
                et.rollback();
            }
            e.printStackTrace();
        }
    }
    static void fetchAllPassangers(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("many2OneOne");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT p FROM Passanger p");
        if(query!=null){
            for(Object p : query.getResultList()){
                System.out.println(p);
            }
        }else{
            System.out.println("Unable to Fetch Passangers");
        }
    }
}
