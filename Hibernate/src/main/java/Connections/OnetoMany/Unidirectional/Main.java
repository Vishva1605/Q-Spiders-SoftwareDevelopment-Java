package Connections.OnetoMany.Unidirectional;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        insertEmployees();
//        addEmployee(1);
//        fetchByEmployeeName("vishva");
//        fetchAllEmployees();
        updateCompanyEmail(1,"abcdef@gmail.com");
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

    static void addEmployee(int companyId){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2ManyOne");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Company company = em.find(Company.class,companyId);
            if(company!=null){
                Employee e = new Employee();
                e.setName("ramesh");
                e.setGender("Male");
                e.setEmail("abcd@gmail.com");
                e.setPhoneNo(9182871819l);
                e.setRole(Role.DEVELOPER);

                List<Employee> employeesList = company.getEmployeeList();
                employeesList.add(e);
                em.persist(e);
                et.commit();
                System.out.println("Employee Added Successfully");
            }else{
                System.out.println("Company Id Not Found");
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

    static void fetchByEmployeeName(String name){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2ManyOne");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT e FROM Employee e WHERE e.name LIKE :name").setParameter("name",name+"%");
        if(query!=null){
            List<Employee> employeeList = query.getResultList();
            for(Employee e : employeeList){
                System.out.println(e);
            }
        }else{
            System.out.println("No Such Names Found");
        }
    }
    static void fetchAllEmployees() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2ManyOne");
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT e FROM Employee e");
        if (query != null) {
            List<Employee> employeeList = query.getResultList();
            for (Employee e : employeeList) {
                System.out.println(e);
            }
        } else {
            System.out.println("No Such Names Found");
        }
    }
    static void updateCompanyEmail(int companyId, String email){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("one2ManyOne");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        try{
            et.begin();
            Company company = em.find(Company.class,companyId);
            if(company!=null){
                company.setEmail(email);
                et.commit();
                System.out.println("Email Updated Successfully");
            }else{
                System.out.println("No Company Found");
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
