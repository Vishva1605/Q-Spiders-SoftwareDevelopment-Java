package com.practice.collections.arraylist;

import java.io.*;
import java.util.*;

public class EmployeeFilter {
    public static void main(String[] args) {
        List bag = new ArrayList();
        bag.add(new Employee(1, "vishva", 40000));
        bag.add(new Employee(2, "shyam", 70000));
        bag.add(new Employee(3, "lalitha", 20000));
        bag.add(new Employee(4, "srinivasan", 25000));
        bag.add(new Employee(5, "akash", 12000));
        File file = new File("src/com/practice/collections/arraylist/filter.txt");
        try (FileWriter fw = new FileWriter(file)) {
            fw.write("List of Employees Earning Less than 30000\n");
            for (int i = 0; i < bag.size(); i++) {
//                Employee e = (Employee)bag.get(i);
//                if(e.salary<30000)
//                (OR)
                if (((Employee)bag.get(i)).salary < 30000) {
                    fw.write(bag.get(i).toString()+"\n");
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString(){
        return "ID : "+id+" || Name : "+name+" || Salary : "+salary;
    }
}
