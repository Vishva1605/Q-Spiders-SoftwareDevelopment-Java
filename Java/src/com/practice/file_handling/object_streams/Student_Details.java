package com.practice.file_handling.object_streams;

import java.io.*;

public class Student_Details {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/object_streams/text_files/student.txt");
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))){
            oos.writeObject(new Student(1,"Tom",32));
            oos.writeObject(new Student(2,"Jerry",89));
            oos.writeObject(new Student(3,"Dog",65));
            try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))){
                while(true){
                    try{
                        System.out.println(ois.readObject());
                    }catch(EOFException e){
                        break;
                    }
                }
            }
        }catch(Exception e){
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
