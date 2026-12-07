package com.practice.projects.aadhar;

import java.util.*;

public class People {
    static Scanner sc = new Scanner(System.in);
    static AadharDetails[] aadhar;
    static boolean peopleAdded = false;

    public static void main(String[] args) throws Exception {
        boolean aadharPortal = true;
        do {
            System.out.println("\tAadhar Portal");
            System.out.println("----------------------");
            System.out.println("1 | addPeople()");
            System.out.println("2 | getInfo()");
            System.out.println("3 | setInfo()");
            System.out.println("4 | exit()");
            System.out.println("----------------------");
            Thread.sleep(1500);
            System.out.print("Enter Your Choice : ");
            int choice;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("\nInvalid Input\n");
                Thread.sleep(1000);
                return;
            }
            sc.nextLine();
            switch (choice) {
                case 1 -> addPeople();
                case 2 -> getInfo();
                case 3 -> setInfo();
                case 4 -> {
                    System.out.println("Exiting...");
                    Thread.sleep(1000);
                    aadharPortal = false;
                }
                default -> {
                    System.out.println("\nInvalid Choice! Try Again\n");
                    Thread.sleep(1000);
                }
            }
        } while (aadharPortal);
    }

    public static void addPeople() {
        System.out.print("How Many people you wanna add : ");
        int n;
        try {
            n = sc.nextInt();
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("\nInvalid Input\n");
            return;
        }
        if(n<0){
            System.out.println("Invalid Input");
            return;
        }
            aadhar = new AadharDetails[n];
        for (int i = 0; i < aadhar.length; i++) {
            String name;
            long phone;
            String[] address = new String[3];
            String aadharNo;
            String dob;
            try {
                //name
                System.out.print("Enter Name : ");
                name = sc.nextLine();
                //phone no
                System.out.print("Enter Phone : ");
                phone = sc.nextLong();
                sc.nextLine();
                //address
                System.out.print("Enter State : ");
                address[0] = sc.nextLine();
                System.out.print("Enter District : ");
                address[1] = sc.nextLine();
                System.out.print("Enter City : ");
                address[2] = sc.nextLine();
                //aadhar no
                System.out.print("Enter Aadhar.No : ");
                aadharNo = sc.nextLine();
                //dob
                System.out.print("Enter DOB(DD/MM/YYYY) : ");
                dob = sc.nextLine();
            }catch(Exception e){
                System.out.println("\nInvalid Input\n");
                return;
            }
            //storing
            aadhar[i] = new AadharDetails(name, phone, address, aadharNo, dob);
        }
        System.out.println("\n"+n+" People Added Successfully\n");
        if (aadhar.length != 0) {
            peopleAdded = true;
        }
    }

    public static void getInfo() throws Exception {
        if (!peopleAdded) {
            System.out.println("\nAdd People First\n");
            return;
        }
        boolean getInfo = true;
        do {
            System.out.println("\tGET INFO Menu");
            System.out.println("-------------------------");
            for (int i = 0; i < aadhar.length; i++) {
                System.out.println((i + 1) + " | " + aadhar[i].getName());
            }
            System.out.println((aadhar.length + 1) + " | exit()");
            System.out.println("-------------------------");
            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == (aadhar.length + 1)) {
                getInfo = false;
            } else {
                getDetails(choice);
            }
        } while (getInfo);
    }

    public static void getDetails(int choice) throws Exception {
        int n = choice - 1;
        System.out.println("\tDETAILS");
        System.out.println("--------------------");
        System.out.println("Name    : " + aadhar[n].getName());
        System.out.println("Phone   : " + aadhar[n].getPhone());
        System.out.println("Address : " + aadhar[n].getAddress());
        System.out.println("Aadhar.No : " + aadhar[n].getAadharNo());
        System.out.println("DOB : " + aadhar[n].getDob());
        System.out.println("--------------------");
        Thread.sleep(2000);
    }

    public static void setInfo() throws Exception {
        if (!peopleAdded) {
            System.out.println("Add People First");
            return;
        }
        boolean setInfo = true;
        do {
            System.out.println("\tSET INFO Menu");
            System.out.println("-------------------------");
            for (int i = 0; i < aadhar.length; i++) {
                System.out.println((i + 1) + " | " + aadhar[i].getName());
            }
            System.out.println((aadhar.length + 1) + " | exit()");
            System.out.println("-------------------------");
            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == (aadhar.length + 1)) {
                setInfo = false;
            } else {
                boolean exit = true;
                do{
                System.out.println("\tMENU");
                System.out.println("------------------");
                System.out.println("1 | setName()");
                System.out.println("2 | setPhone()");
                System.out.println("3 | setAddress()");
                System.out.println("4 | setAadharNo()");
                System.out.println("5 | setDob()");
                System.out.println("6 | exit()");
                System.out.println("------------------");
                System.out.print("Enter your Choice : ");
                int n = sc.nextInt();
                sc.nextLine();
                switch(n) {
                    case 1 -> {
                        System.out.print("Enter new Name : ");
                        String name = sc.nextLine();
                        if (verify(choice)) {
                            aadhar[choice-1].setName(name);
                            System.out.println("Modified");
                        }
                    }
                    case 2 -> {
                        System.out.print("Enter new Phone : ");
                        long phone = sc.nextLong();
                        if (verify(choice)) {
                            aadhar[choice-1].setPhone(phone);
                            System.out.println("Modified");
                        }
                    }
                    case 3 -> {
                        System.out.println("Enter new Address");
                        String[] address = new String[3];
                        System.out.print("\tEnter State : ");
                        address[0] = sc.nextLine();
                        System.out.print("\tEnter District : ");
                        address[1] = sc.nextLine();
                        System.out.print("\tEnter City : ");
                        address[2] = sc.nextLine();
                        if (verify(choice)) {
                            aadhar[choice-1].setAddress(address);
                            System.out.println("Modified");
                        }
                    }
                    case 4 -> {
                        System.out.print("Enter new Aadhar.No : ");
                        String aadharNo = sc.nextLine();
                        if (verify(choice)) {
                            aadhar[choice-1].setAadharNo(aadharNo);
                            System.out.println("Modified");
                        }
                    }
                    case 5 -> {
                        System.out.print("Enter new DOB : ");
                        String dob = sc.nextLine();
                        if (verify(choice)) {
                            aadhar[choice-1].setDob(dob);
                            System.out.println("Modified");
                        }
                    }
                    case 6 -> {
                        exit = false;
                    }
                    default -> System.out.println("Invalid input ");
                }
                }while(exit);
            }
        } while (setInfo);
    }

    public static boolean verify(int n){
        System.out.print("Enter Phone : ");
        long phone = sc.nextLong();
        if(phone!=aadhar[n-1].getPhone()){
            return false;
        }
        int otp = (int)(Math.random()*9000)+1000;
        System.out.println("OTP Recieved : "+otp);
        System.out.print("Enter OTP : ");
        int eotp = sc.nextInt();
        if(otp==eotp){
            return true;
        }
        return false;
    }
}