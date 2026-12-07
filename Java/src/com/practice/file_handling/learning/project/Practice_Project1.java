package com.practice.file_handling.learning.project;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

class Student{
    String name;
    int marks;
    Student(String name,int marks){
        this.name = name;
        this.marks = marks;
    }
    @Override
    public String toString(){
        return name+" "+marks;
    }
}
public class Practice_Project1 {
    public static void main(String[] args) throws IOException {
        Student s1 = new Student("Vishva",38);
        Student s2 = new Student("Aki",67);
        Student s3 = new Student("Perusu",45);
        Student s4 = new Student("Akilan",33);
        Student s5 = new Student("Janani",27);
        Student[] students = {s1,s2,s3,s4,s5};
        File file = new File("src/com/practice/file_handling/text_files/Practice_Project1.txt");
        file.createNewFile();
        FileWriter fw = new FileWriter(file);
        fw.write("Here All the Failed Students Has Been Listed\n");
        for(int i=0;i<students.length;i++){
            if(students[i].marks < 35){
                fw.write(students[i]+"\n");
            }
        }
        fw.flush();
        fw.close();
        System.out.println("Done");
    }
}