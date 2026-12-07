package com.practice.java8.non_static_method_reference;

public class Main2 {
    public static void main(String[] args) {
        Employee e = new Employee("Vishva",50000);
        Factory f = e :: displaySalary;
        f.print();
    }
}
class Employee{
    String name;
    double salary;
    Employee(String name,double salary){
        this.name = name;
        this.salary = salary;
    }
    void displaySalary(){
        System.out.println(name+" Salary : "+salary);
    }
}
@FunctionalInterface
interface Factory{
    void print();
}