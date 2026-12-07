package com.practice.file_handling.object_streams;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeSalaryDetails {
    public static void main(String[] args) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("src/com/practice/file_handling/object_streams/text_files/employee.txt")))) {
            List<Employee> employeeList = new ArrayList<>(
                    List.of(new Employee(1, "naruto", 15000),
                            new Employee(2, "sasuke", 20000),
                            new Employee(3, "boruto", 25000),
                            new Employee(4, "hinata", 35000),
                            new Employee(5, "kurama", 30000))
            );
            oos.writeObject(employeeList);
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("src/com/practice/file_handling/object_streams/text_files/employee.txt")))) {
                List<Employee> employees = (List<Employee>) ois.readObject();
                for (Employee e : employees) {
                    if(e.getSalary()>25000){
                        System.out.println(e);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs : " + e.getMessage());
        }
    }
}
