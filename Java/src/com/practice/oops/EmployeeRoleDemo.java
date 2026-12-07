package com.practice.oops;

public class EmployeeRoleDemo {
    public static void main(String[] args) {
        Employee e = new Employee("Akshaya",EmployeeRole.DEVELOPER);
        e.displayDetails();
    }
}
enum EmployeeRole{
    MANAGER(80000),
    DEVELOPER(60000),
    TESTER(40000),
    HR(35000);
    private double salary;
    EmployeeRole(double salary){
        this.salary = salary;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }
    public double getSalary(){
        return this.salary;
    }
}
class Employee{
    private String name;
    private EmployeeRole role;
    Employee(String name,EmployeeRole role){
        this.name = name;
        this.role = role;
    }
    public void displayDetails(){
        System.out.println("\t\tEMPLOYEE DETAILS");
        System.out.println("-------------------------------");
        System.out.println("Employee : "+name);
        System.out.println("Role     : "+role.name());
        System.out.println("Salary   : "+role.getSalary());
        System.out.println("-------------------------------");
    }
}