package Connections.OnetoMany.Unidirectional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        insertEmployees();
    }
    static void insertEmployees(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2ManyOne");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Employee e1 = new Employee();
            e1.setName("Vishva");
            e1.setGender("Male");
            e1.setPhoneNo(9384998871l);
            e1.setEmail("abc@gmail.com");
            e1.setRole(Role.TESTER);

            Employee e2 = new Employee();
            e2.setName("Vishva");
            e2.setGender("Male");
            e2.setPhoneNo(9384998871l);
            e2.setEmail("abc@gmail.com");
            e2.setRole(Role.TESTER);

            Employee e3 = new Employee();
            e3.setName("Vishva");
            e3.setGender("Male");
            e3.setPhoneNo(9384998871l);
            e3.setEmail("abc@gmail.com");
            e3.setRole(Role.TESTER);

            em.persist(e1);
            em.persist(e2);
            em.persist(e3);

            List<Employee> employeeList = new ArrayList<>();
            employeeList.add(e1);
            employeeList.add(e2);
            employeeList.add(e3);

            Company company = new Company();
            company.setName("TCS");
            company.setLocation("Chennai");
            company.setEmail("tcs@gmail.com");
            company.setEmployeeList(employeeList);

            em.persist(company);

            et.commit();
            System.out.println("Insertion Successful");
        }catch (Exception e){
            if(et.isActive()){
                et.rollback();
            }
            e.printStackTrace();
        }
    }
}
