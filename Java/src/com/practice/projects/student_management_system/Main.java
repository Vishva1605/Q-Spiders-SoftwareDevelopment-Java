package com.practice.projects.student_management_system;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Student[] students = new Student[4];
//    static Student[] students = {
//            new Student("Arun", 21, 1001, 9876543210L, "Chennai", "Tamil Nadu"),
//            new Student("Bala", 22, 1002, 9123456780L, "Coimbatore", "Tamil Nadu"),
//            new Student("Karthik", 20, 1003, 9988776655L, "Madurai", "Tamil Nadu"),
//            new Student("Vijay", 23, 1004, 9012345678L, "Bengaluru", "Karnataka")
//    };
    public static void main(String[] args) throws Exception {
        System.out.println("""
        NOTE:
        1. Name, city, and state must not be empty and should contain only letters and spaces.
        2. Age must be between 1 and 100.
        3. Student ID must contain exactly 4 digits.
        4. Contact number must contain exactly 10 digits.
        5. Invalid input type (e.g., entering text for a number) will terminate the program.
        """);
        boolean exit = false;
        do {
            System.out.println("\nSTUDENT MANAGEMENT SYSTEM");
            System.out.println("-------------------------------");
            System.out.println("1 | ADD STUDENT");
            System.out.println("2 | REMOVE STUDENT");
            System.out.println("3 | SEARCH STUDENT");
            System.out.println("4 | UPDATE STUDENT");
            System.out.println("5 | DELETE STUDENT");
            System.out.println("6 | DISPLAY STUDENT");
            System.out.println("7 | EXIT");
            System.out.println("-------------------------------\n");
            Thread.sleep(1500);
            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> displayStudent();
                case 7 -> exit = true;
                default -> System.out.println("Invalid Choice");
            }
        } while (!exit);
        System.out.println("Thank You!");
    }
    // ADDING STUDENT
    public static void addStudent() {
        int idx = availableStudentIndex();
        if (idx == -1) {
            System.out.println("Students List is Full");
            return;
        }
        String name;
        int age;
        int id;
        long contact;
        String city;
        String state;
        boolean nameCheck = false;
        do {
            System.out.print("Enter Student Name : ");
            name = sc.nextLine();
            boolean letter = true;
            for (char ch : name.trim().toCharArray()) {
                if (!Character.isLetter(ch)&&ch!=' ') {
                    letter = false;
                    break;
                }
            }
            if (!letter) {
                System.out.println("Name not contain any Digits");
            } else if (name.trim().isEmpty()) {
                System.out.println("Name should not be null");
            } else {
                nameCheck = true;
            }
        } while (!nameCheck);
        boolean ageCheck = false;
        do {
            System.out.print("Enter Student Age : ");
            age = sc.nextInt();
            sc.nextLine();
            if (age > 0 && age <= 100) {
                ageCheck = true;
            } else {
                System.out.println("Age must be 1-100");
            }
        } while (!ageCheck);
        boolean idCheck = false;
        do {
            System.out.print("Enter Student Id : ");
            id = sc.nextInt();
            sc.nextLine();
            if (id >= 1000 && id <= 9999) {
                idCheck = true;
            } else {
                System.out.println("id must contain 4 digit");
            }
        } while (!idCheck);
        boolean contactCheck = false;
        do {
            System.out.print("Enter Student Contact : ");
            contact = sc.nextLong();
            sc.nextLine();
            if (contact >= 1000000000L && contact <= 9999999999L) {
                contactCheck = true;
            } else {
                System.out.println("contact must contain 10 digits");
            }
        } while (!contactCheck);

        System.out.println("Enter Student Address");
        boolean cityCheck = false;
        do {
            System.out.print("\t\t\tCity : ");
            city = sc.nextLine();
            boolean letter = true;
            for (char ch : city.trim().toCharArray()) {
                if (!Character.isLetter(ch)&&ch!=' ') {
                    letter = false;
                    break;
                }
            }
            if (!letter) {
                System.out.println("City not contain any Digits");
            } else if (city.trim().isEmpty()) {
                System.out.println("City should not be null");
            } else {
                cityCheck = true;
            }
        } while (!cityCheck);
        boolean stateCheck = false;
        do {
            System.out.print("\t\t\tState : ");
            state = sc.nextLine();
            boolean letter = true;
            for (char ch : state.trim().toCharArray()) {
                if (!Character.isLetter(ch)&&ch!=' ') {
                    letter = false;
                    break;
                }
            }
            if (!letter) {
                System.out.println("State not contain any Digits");
            } else if (state.trim().isEmpty()) {
                System.out.println("State should not be null");
            } else {
                stateCheck = true;
            }
        } while (!stateCheck);
        students[idx] = new Student(name, age, id, contact, city, state);
        System.out.println("Student Added SuccessFully");
    }
    public static int availableStudentIndex() {
        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                return i;
            }
        }
        return -1;
    }
    //REMOVE STUDENT
    public static void removeStudent(){
        System.out.print("Enter the Id : ");
        int id = sc.nextInt();sc.nextLine();
        for(int i=0;i<students.length;i++){
            if(students[i] != null && students[i].getId()==id){
                students[i]=null;
                System.out.println("Student Removed Successfully");
                return;
            }
        }
        System.out.println("Student ID Not Found");
    }
    //SEARCH STUDENT
    public static void searchStudent(){
        System.out.print("Enter the Id : ");
        int id = sc.nextInt();sc.nextLine();
        for(int i=0;i<students.length;i++){
            if(students[i] != null && students[i].getId()==id){
                System.out.println("STUDENT DETAIL");
                System.out.println("--------------------");
                System.out.println("Name    : "+students[i].getName());
                System.out.println("Age     : "+students[i].getAge());
                System.out.println("Id      : "+students[i].getId());
                System.out.println("Contact : "+students[i].getContact());
                System.out.println("Address : City = "+students[i].getAddress().getCity()+" | State = "+students[i].getAddress().getState());
                System.out.println("--------------------");
                return;
            }
        }
        System.out.println("Student Id Not Found");
    }
    //UPDATE STUDENT
    public static void updateStudent(){
        System.out.print("Enter the Id : ");
        int id = sc.nextInt();sc.nextLine();
        for(int i=0;i<students.length;i++){
            if(students[i]!=null&&students[i].getId()==id){
                boolean exitUpdate = false;
                do{
                    System.out.println("UPDATE MENU");
                    System.out.println("-----------------");
                    System.out.println("1 | NAME\n2 | CONTACT\n3 | ADDRESS\n4 | EXIT");
                    System.out.println("-----------------");
                    System.out.print("Enter Your Choice : ");
                    int choice = sc.nextInt();sc.nextLine();
                    switch(choice){
                        case 1 ->{
                            String name;
                            boolean nameCheck = false;
                            do {
                                System.out.print("Enter New Student Name : ");
                                name = sc.nextLine();
                                boolean letter = true;
                                for (char ch : name.trim().toCharArray()) {
                                    if (!Character.isLetter(ch)&&ch!=' ') {
                                        letter = false;
                                        break;
                                    }
                                }
                                if (!letter) {
                                    System.out.println("Name not contain any Digits");
                                } else if (name.trim().isEmpty()) {
                                    System.out.println("Name should not be null");
                                } else {
                                    nameCheck = true;
                                }
                            } while (!nameCheck);
                            students[i].setName(name);
                            System.out.println("Name Updated");
                        }
                        case 2 -> {
                            long contact;
                            boolean contactCheck = false;
                            do {
                                System.out.print("Enter New Student Contact : ");
                                contact = sc.nextLong();
                                sc.nextLine();
                                if (contact >= 1000000000L && contact <= 9999999999L) {
                                    contactCheck = true;
                                } else {
                                    System.out.println("contact must contain 10 digits");
                                }
                            } while (!contactCheck);
                            students[i].setContact(contact);
                            System.out.println("Contact Updated");
                        }
                        case 3 -> {
                            String city;String state;
                            System.out.println("Enter New Student Address ");
                            boolean cityCheck = false;
                            do {
                                System.out.print("\t\tCity : ");
                                city = sc.nextLine();
                                boolean letter = true;
                                for (char ch : city.trim().toCharArray()) {
                                    if (!Character.isLetter(ch)&&ch!=' ') {
                                        letter = false;
                                        break;
                                    }
                                }
                                if (!letter) {
                                    System.out.println("City not contain any Digits");
                                } else if (city.trim().isEmpty()) {
                                    System.out.println("City should not be null");
                                } else {
                                    cityCheck = true;
                                }
                            } while (!cityCheck);
                            boolean stateCheck = false;
                            do {
                                System.out.print("\t\tState : ");
                                state = sc.nextLine();
                                boolean letter = true;
                                for (char ch : state.trim().toCharArray()) {
                                    if (!Character.isLetter(ch)&&ch!=' ') {
                                        letter = false;
                                        break;
                                    }
                                }
                                if (!letter) {
                                    System.out.println("State not contain any Digits");
                                } else if (state.trim().isEmpty()) {
                                    System.out.println("State should not be null");
                                } else {
                                    stateCheck = true;
                                }
                            } while (!stateCheck);
                            students[i].getAddress().setCity(city);
                            students[i].getAddress().setState(state);
                            System.out.println("Address Updated");
                        }
                        case 4 -> exitUpdate = true;
                        default -> System.out.println("Invalid Choice");
                    }
                }while(!exitUpdate);
                System.out.println("Exited From UPDATE MENU");
                return;
            }
        }
        System.out.println("Student Id Not Found");
    }
    //DELETE STUDENT
    public static void deleteStudent(){
        for(int i=0;i<students.length;i++){
            students[i] = null;
        }
        System.out.println("Student List Deleted");
    }
    //DISPLAY STUDENT
    public static void displayStudent(){
        boolean found = false;
        System.out.println("ALL STUDENT DETAILS");
        System.out.println("-----------------------");
        for(int i=0;i<students.length;i++){
            if(students[i]!=null){
                found = true;
                System.out.print("Name : "+students[i].getName());
                System.out.print(" | Age : "+students[i].getAge());
                System.out.print(" | Id : "+students[i].getId());
                System.out.print(" | Contact : "+students[i].getContact());
                System.out.print(" || Address -> City : "+students[i].getAddress().getCity()+" | Address : "+students[i].getAddress().getState()+"\n");
            }
        }
        System.out.println("-----------------------");
        if(!found){
            System.out.println("Student List is Empty");
        }
    }
}
