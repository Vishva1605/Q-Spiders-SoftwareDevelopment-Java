package com.practice.projects.doctor_patient_management;

public class Patient {
    private String name;
    private int age;
    Doctor[] doctors = new Doctor[3];
    int i=0;
    public Patient(String name,int age){
        this.name = name;
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public void addDoctor(Doctor d){
        if(i==3){
            System.out.println("Maximum Doctors are Assigned to Patient "+name);
            return;
        }
        doctors[i] = d;
        System.out.println("Doctor "+doctors[i].getName()+"Assigned to Patient "+name);
        i++;
    }
    public void displayDoctors(){
        if(i==0){
            System.out.println("No Doctors Assigned to Patient "+name);
            return;
        }
        System.out.println("PATIENT NAME : "+name);
        System.out.println("-----------------------");
        for(Doctor d : doctors){
            if(d==null) break;
            System.out.println("Name : "+d.getName()+" | Specialization : "+d.getSpecialization());
        }
        System.out.println("-----------------------");
    }
}
