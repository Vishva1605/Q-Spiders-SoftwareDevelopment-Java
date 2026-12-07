package com.practice.file_handling.object_streams;

import java.io.*;

public class Transient_Keyword {
    public static void main(String[] args) {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("src/com/practice/file_handling/object_streams/text_files/employee.txt")))){
            oos.writeObject(new Employee(2216176,"padaiyappa",99999.00,"Na Oru Thadava Sonna Nooru Thadava Sonna Mathiri"));
            try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("src/com/practice/file_handling/object_streams/text_files/employee.txt")))){
                Employee e = (Employee) ois.readObject();
                System.out.println("Employee Id       : "+e.getId());
                System.out.println("Employee Name     : "+e.getName());
                System.out.println("Employee Salary   : "+e.getSalary());
                System.out.println("Employee Password : "+e.getPassword());
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
