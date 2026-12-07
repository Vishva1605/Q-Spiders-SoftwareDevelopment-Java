package com.practice.java8.constructor_method_reference;

public class Main1 {
    public static void main(String[] args) {
        StudentCreator s1 = Student::new;
        s1.create("Vishva");
    }
}
class Student{
    String name;
    Student(String name){
        this.name= name;
        System.out.println("Name : "+name);
    }
}
@FunctionalInterface
interface StudentCreator{
    Student create(String name);
}