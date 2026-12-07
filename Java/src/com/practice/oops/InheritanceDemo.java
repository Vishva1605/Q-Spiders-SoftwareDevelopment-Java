package com.practice.oops;
public class InheritanceDemo{
    public static void main(String[] args){
        TestEngineer te = new TestEngineer(1,"vishva","Test Architech",50000);
        te.details();
        Developer de = new Developer(1, "Akshaya", "Software Developer", 50000);
        de.details();
    }
}
class Person {
    int eid;
    String ename;
    public Person(int eid,String ename){
        this.eid = eid;
        this.ename = ename;
    }
}
class TestEngineer extends Person{
    String designation;
    int salary;
    public TestEngineer(int eid, String ename,String designation,int salary) {
        super(eid, ename);
        this.designation = designation;
        this.salary = salary;
    }
    public void details(){
        System.out.println("Eid : "+eid);
        System.out.println("Ename : "+ename);
        System.out.println("Designation : "+designation);
        System.out.println("Salary : "+salary);
    }
}
class Developer extends Person{
    String designation;
    int salary;
    public Developer(int eid, String ename,String designation,int salary) {
        super(eid, ename);
        this.designation = designation;
        this.salary = salary;
    }
    public void details(){
        System.out.println("Eid : "+eid);
        System.out.println("Ename : "+ename);
        System.out.println("Designation : "+designation);
        System.out.println("Salary : "+salary);
    }
}