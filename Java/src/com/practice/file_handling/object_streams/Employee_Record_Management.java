package com.practice.file_handling.object_streams;

import java.io.*;

public class Employee_Record_Management {
    public static void main(String[] args) {
        try(ObjectOutput oo = new ObjectOutputStream(new FileOutputStream(new File("src/com/practice/file_handling/object_streams/text_files/employee.txt")))){
            Employee[] employees = new Employee[3];
            employees[0] = new Employee(101,"luffy",10000);
            employees[1] = new Employee(102,"zoro",60000);
            employees[2] = new Employee(103,"sanji",45000);
            for(Employee e : employees){
                oo.writeObject(e);
            }
            try(ObjectInput oi = new ObjectInputStream(new FileInputStream(new File("src/com/practice/file_handling/object_streams/text_files/employee.txt")))){
                Employee ref;
                System.out.println("EMPLOYEES EARN ABOVE 40,000 RS");
                System.out.println("--------------------------------");
                while(true){
                    try{
                        ref = (Employee) oi.readObject();
                        if(ref.getSalary()>40000){
                            System.out.println(ref);
                        }
                    }catch(EOFException e){
                        break;
                    }
                }
                System.out.println("--------------------------------");
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
        try(ObjectOutput oo = new ObjectOutputStream(new FileOutputStream(new File("src/com/practice/file_handling/object_streams/text_files/employee.txt"),true)){
            @Override
            protected void writeStreamHeader() throws IOException{
                reset();
            }
        }){
            Employee[] employees = new Employee[2];
            employees[0] = new Employee(104,"ussop",35000);
            employees[1] = new Employee(105,"nami",30000);
            for(Employee e : employees){
                oo.writeObject(e);
            }
            try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("src/com/practice/file_handling/object_streams/text_files/employee.txt")))){
                System.out.println("ALL EMPLOYEE DETAILS");
                System.out.println("--------------------------------");
                while(true){
                    try{
                        System.out.println(ois.readObject());
                    }catch(EOFException e){
                        break;
                    }
                }
                System.out.println("--------------------------------");
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
