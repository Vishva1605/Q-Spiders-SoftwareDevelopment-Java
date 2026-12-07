package com.practice.java8;

import java.util.*;

class Employee{
    int id;
    String name;
    double salary;
    Employee(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    @Override
    public String toString(){
        return "["+id+", "+name+", "+salary+"]\n";
    }
}
class lamda2 {
    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
                new Employee(101,"Vishva",50000),
                new Employee(102,"Shyam",60000),
                new Employee(103,"Lalitha",9000),
                new Employee(104,"Srinivasan",5000)
        );

        list.sort((a, b) -> Double.compare(a.salary,b.salary));
        System.out.println(list);
    }
}
