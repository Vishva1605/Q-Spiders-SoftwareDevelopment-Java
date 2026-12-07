package com.practice.projects.doctor_patient_management;

public class Doctor {
    private String name;
    private String specialization;
    Patient[] patients = new Patient[3];
    int i = 0;
    public Doctor(String name,String specialization){
        this.name = name;
        this.specialization = specialization;
    }
    public String getName(){
        return name;
    }
    public String getSpecialization(){
        return specialization;
    }
    public void addPatient(Patient p){
        if(i==3){
            System.out.println("Maximum Patients are Assigned to Doctor "+name);
            return;
        }
        patients[i]  = p;
        p.addDoctor(this);
        System.out.println("Patient "+patients[i].getName()+"Assigned to Doctor "+name);
        i++;
    }
    public void displayPatients(){
        if(i==0){
            System.out.println("No Patients Assigned to Doctor "+name);
            return;
        }
        System.out.println("DOCTOR NAME : "+name+" | Specialization : "+specialization);
        System.out.println("-----------------------");
        for(Patient p : patients){
            if(p==null) break;
            System.out.println("Name : "+p.getName()+" | Age : "+p.getAge());
        }
        System.out.println("-----------------------");
    }
}
