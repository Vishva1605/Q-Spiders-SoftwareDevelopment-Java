package com.practice.java8;
import java.util.HashSet;
import java.util.Objects;

class Student{
    int id;
    String name;
    Student(int id,String name){
        this.id = id;
        this.name = name;
    }
    @Override
    public boolean equals(Object o){
        Student s = (Student) o;
        return this.id==s.id && this.name.equals(s.name);
    }
    @Override
    public int hashCode(){
        return Objects.hash(id,name);
    }
}
public class demo {
    public static void main(String[] args) {
        HashSet<Object> set = new HashSet<>();
        set.add(new Student(2,"akshaya"));
        set.add(new Student(2,"akshaya"));
        set.add(new Student(2,"akshaya"));
        System.out.println(set);
    }
}
