package Connections.OnetoOne.BiDirectional;

import jakarta.persistence.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
//        insertCarAndEngine();
//        fetchAllFromCar();
//        removeEngine("QWER12345");
        removeCar(1);
    }
    static void insertCarAndEngine(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2OneTwo");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Car car = new Car();
            car.setBrand("BMW");
            car.setColor("Black");
            car.setModel("BMW69");
            car.setPrice(7_600_000);

            Engine engine = new Engine();
            engine.seteNo("QWER12345");
            engine.setChassisNo("87651234");
            engine.setType("Petrol");
            engine.setCc("1500CC");

            car.setEngine(engine);
            engine.setCar(car);

            em.persist(car);
            em.persist(engine);
            et.commit();

            System.out.println("Insertion Successful");
        } catch (Exception e) {
            if(et.isActive()){
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
    static void fetchCarById(int id){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2OneTwo");
        EntityManager em = emf.createEntityManager();
        Car car = em.find(Car.class,id);
        if(car!=null){
            System.out.println(car);
        }else{
            System.out.println("Id Not Found");
        }
        em.close();
        emf.close();
    }
    static void fetchEngineById(String eNo){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2OneTwo");
        EntityManager em = emf.createEntityManager();
        Engine engine = em.find(Engine.class,eNo);
        if(engine!=null){
            System.out.println(engine);
        }else{
            System.out.println("Id Not Found");
        }
        em.close();
        emf.close();
    }
    static void fetchAllFromCar(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2OneTwo");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT c FROM Car c");
        List<Car> cars = query.getResultList();
        if(cars.isEmpty()){
            System.out.println("No Cars Found");
        }else{
           for(Car c : cars){
               System.out.println(c);
           }
        }
        em.close();
        emf.close();
    }
    static void updateCar(int id){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2OneTwo");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Car car = em.find(Car.class,id);
            if(car!=null){
                car.setBrand("Audi");
                em.merge(car);
                et.commit();
                System.out.println("Update Successful");
            }else{
                System.out.println("Id Not Found");
            }
        } catch (Exception e) {
            if(et.isActive()){
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
    static void updateEngine(String eNo){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2OneTwo");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Engine engine = em.find(Engine.class,eNo);
            if(engine!=null){
                engine.getCar().setBrand("Rolls Royce");
                em.merge(engine);
                et.commit();
                System.out.println("Update Successful");
            }else{
                System.out.println("eNo Not Found");
            }
        } catch (Exception e) {
            if(et.isActive()){
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    static void removeEngine(String eNo){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2OneTwo");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Engine engine = em.find(Engine.class,eNo);
            if(engine!=null){
                engine.getCar().setEngine(null); // removed connection
                em.remove(engine);
                et.commit();
                System.out.println("Delete Successful");
            }else{
                System.out.println("eNo Not Found");
            }
        } catch (Exception e) {
            if(et.isActive()){
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    static void removeCar(int id){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2OneTwo");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Car car = em.find(Car.class,id);
            if(car!=null){
                em.remove(car);
                et.commit();
                System.out.println("Delete Successful");
            }else{
                System.out.println("eNo Not Found");
            }
        } catch (Exception e) {
            if(et.isActive()){
                et.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
