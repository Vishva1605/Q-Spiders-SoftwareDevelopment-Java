package com.practice.projects.student_management_system;

public class Student extends Person {
    private int id;
    private long contact;
    private Address address;
    public Student(String name,int age,int id,long contact,String city,String state){
        super(name,age);
        this.id = id;
        this.contact = contact;
        this.address= new Address(city,state);
    }
    public int getId(){
        return id;
    }
    public long getContact(){
        return contact;
    }
    public Address getAddress(){
        return address;
    }
    public void setContact(long contact){
        this.contact = contact;
    }
}
