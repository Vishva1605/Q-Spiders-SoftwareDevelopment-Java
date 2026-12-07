package com.practice.projects.doctor_patient_management;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static Doctor[] doctors = new Doctor[3];
    static Patient[] patients = new Patient[3];

    static int doctorCount = 0;
    static int patientCount = 0;

    public static void main(String[] args) {

        System.out.println("==================================================");
        System.out.println("       DOCTOR - PATIENT MANAGEMENT SYSTEM");
        System.out.println("==================================================");

        boolean exit = false;

        while (!exit) {

            System.out.println("\n==================== MENU ====================");
            System.out.println("1. Add Doctor");
            System.out.println("2. Add Patient");
            System.out.println("3. Assign Patient to Doctor");
            System.out.println("4. View All Doctors");
            System.out.println("5. View All Patients");
            System.out.println("6. View Doctor's Patients");
            System.out.println("7. View Patient's Doctors");
            System.out.println("8. Exit");
            System.out.println("==============================================");

            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ================= ADD DOCTOR =================
                case 1 -> addDoctor();

                // ================= ADD PATIENT =================
                case 2 -> addPatient();

                // ================= ASSIGN PATIENT =================
                case 3 -> assignPatient();

                // ================= VIEW ALL DOCTORS =================
                case 4 -> displayAllDoctors();

                // ================= VIEW ALL PATIENTS =================
                case 5 -> displayAllPatients();

                // ================= VIEW DOCTOR'S PATIENTS =================
                case 6 -> displayDoctorPatients();

                // ================= VIEW PATIENT'S DOCTORS =================
                case 7 -> displayPatientDoctors();

                // ================= EXIT =================
                case 8 -> {
                    exit = true;

                    System.out.println("\n==================================================");
                    System.out.println("     Thank You for Using the Management System!");
                    System.out.println("==================================================");
                }

                default ->
                        System.out.println("\nInvalid Choice! Please enter 1 - 8.");
            }
        }

        sc.close();
    }


    // =========================================================
    // ADD DOCTOR
    // =========================================================

    public static void addDoctor() {

        if (doctorCount == doctors.length) {
            System.out.println("\nMaximum Doctors Reached!");
            return;
        }

        System.out.println("\n--------------- ADD DOCTOR ---------------");

        System.out.print("Enter Doctor Name           : ");
        String name = sc.nextLine();

        System.out.print("Enter Doctor Specialization : ");
        String specialization = sc.nextLine();

        doctors[doctorCount] =
                new Doctor(name, specialization);

        doctorCount++;

        System.out.println("\nDoctor Added Successfully!");
    }


    // =========================================================
    // ADD PATIENT
    // =========================================================

    public static void addPatient() {

        if (patientCount == patients.length) {
            System.out.println("\nMaximum Patients Reached!");
            return;
        }

        System.out.println("\n--------------- ADD PATIENT ---------------");

        System.out.print("Enter Patient Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Patient Age  : ");
        int age = sc.nextInt();
        sc.nextLine();

        patients[patientCount] =
                new Patient(name, age);

        patientCount++;

        System.out.println("\nPatient Added Successfully!");
    }


    // =========================================================
    // ASSIGN PATIENT TO DOCTOR
    // =========================================================

    public static void assignPatient() {

        if (doctorCount == 0) {
            System.out.println("\nNo Doctors Available!");
            return;
        }

        if (patientCount == 0) {
            System.out.println("\nNo Patients Available!");
            return;
        }

        System.out.println("\n----------- AVAILABLE DOCTORS -----------");

        for (int i = 0; i < doctorCount; i++) {

            System.out.println(
                    (i + 1) + ". "
                            + doctors[i].getName()
                            + " | "
                            + doctors[i].getSpecialization()
            );
        }

        System.out.print("\nSelect Doctor : ");
        int doctorChoice = sc.nextInt();
        sc.nextLine();

        if (doctorChoice < 1 || doctorChoice > doctorCount) {

            System.out.println("\nInvalid Doctor Selection!");
            return;
        }

        System.out.println("\n----------- AVAILABLE PATIENTS -----------");

        for (int i = 0; i < patientCount; i++) {

            System.out.println(
                    (i + 1) + ". "
                            + patients[i].getName()
                            + " | Age : "
                            + patients[i].getAge()
            );
        }

        System.out.print("\nSelect Patient : ");
        int patientChoice = sc.nextInt();
        sc.nextLine();

        if (patientChoice < 1 || patientChoice > patientCount) {

            System.out.println("\nInvalid Patient Selection!");
            return;
        }

        Doctor doctor = doctors[doctorChoice - 1];
        Patient patient = patients[patientChoice - 1];

        doctor.addPatient(patient);

        System.out.println("\n------------------------------------------");
        System.out.println("Patient Assigned Successfully!");
        System.out.println("Doctor  : " + doctor.getName());
        System.out.println("Patient : " + patient.getName());
        System.out.println("------------------------------------------");
    }


    // =========================================================
    // VIEW ALL DOCTORS
    // =========================================================

    public static void displayAllDoctors() {

        System.out.println("\n==================================================");
        System.out.println("                    ALL DOCTORS");
        System.out.println("==================================================");

        if (doctorCount == 0) {

            System.out.println("No Doctors Available.");
            return;
        }

        for (int i = 0; i < doctorCount; i++) {

            System.out.println("\nDoctor " + (i + 1));
            System.out.println("------------------------------------------");
            System.out.println("Name           : " + doctors[i].getName());
            System.out.println("Specialization : "
                    + doctors[i].getSpecialization());
        }

        System.out.println("------------------------------------------");
    }


    // =========================================================
    // VIEW ALL PATIENTS
    // =========================================================

    public static void displayAllPatients() {

        System.out.println("\n==================================================");
        System.out.println("                   ALL PATIENTS");
        System.out.println("==================================================");

        if (patientCount == 0) {

            System.out.println("No Patients Available.");
            return;
        }

        for (int i = 0; i < patientCount; i++) {

            System.out.println("\nPatient " + (i + 1));
            System.out.println("------------------------------------------");
            System.out.println("Name : " + patients[i].getName());
            System.out.println("Age  : " + patients[i].getAge());
        }

        System.out.println("------------------------------------------");
    }


    // =========================================================
    // VIEW DOCTOR'S PATIENTS
    // =========================================================

    public static void displayDoctorPatients() {

        if (doctorCount == 0) {

            System.out.println("\nNo Doctors Available!");
            return;
        }

        System.out.println("\n----------- SELECT DOCTOR -----------");

        for (int i = 0; i < doctorCount; i++) {

            System.out.println(
                    (i + 1) + ". "
                            + doctors[i].getName()
                            + " | "
                            + doctors[i].getSpecialization()
            );
        }

        System.out.print("\nSelect Doctor : ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice < 1 || choice > doctorCount) {

            System.out.println("\nInvalid Doctor Selection!");
            return;
        }

        System.out.println();

        doctors[choice - 1].displayPatients();
    }


    // =========================================================
    // VIEW PATIENT'S DOCTORS
    // =========================================================

    public static void displayPatientDoctors() {

        if (patientCount == 0) {

            System.out.println("\nNo Patients Available!");
            return;
        }

        System.out.println("\n----------- SELECT PATIENT -----------");

        for (int i = 0; i < patientCount; i++) {

            System.out.println(
                    (i + 1) + ". "
                            + patients[i].getName()
                            + " | Age : "
                            + patients[i].getAge()
            );
        }

        System.out.print("\nSelect Patient : ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice < 1 || choice > patientCount) {

            System.out.println("\nInvalid Patient Selection!");
            return;
        }

        System.out.println();

        patients[choice - 1].displayDoctors();
    }
}