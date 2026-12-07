package com.practice.java8.constructor_method_reference;

public class Main2 {
    public static void main(String[] args) {
        EmployeeCreator e = new EmployeeCreator() {
            @Override
            public void create(String name, double salary) {
                new Employee(name,salary);
            }
        };
//        EmployeeCreator e = (name, salary) -> new Employee(name, salary);
//        EmployeeCreator e = Employee::new;
        e.create("Vishva",50000);
    }
}
class Employee{
    String name;
    Double salary;

    Employee(String name,Double salary){
        this.name = name;
        this.salary = salary;
        System.out.println("Name : "+name +" | Salary : "+salary);
    }
}
@FunctionalInterface
interface EmployeeCreator{
    void create(String name, double salary);
}
