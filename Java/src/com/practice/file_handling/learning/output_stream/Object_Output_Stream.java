package com.practice.file_handling.learning.output_stream;

import java.io.*;

public class Object_Output_Stream {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/text_files/ObjectOutputStream.txt");
        try(FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);){
            oos.writeObject(new Student("Vishva",98));
            System.out.println("Done");
        }catch(IOException e){
            System.out.println("IOException Occurs : "+e.getMessage());
        }
    }
}
class Student implements Serializable{
    String name;
    double marks;
    Student(String name,double marks){
        this.name = name;
        this.marks = marks;
    }
    @Override
    public String toString(){
        return name+" || "+marks;
    }
}
