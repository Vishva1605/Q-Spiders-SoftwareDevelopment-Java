package com.practice.projects.login;

import java.util.*;

public class Main {
    static int uid;
    static int password;
    static long phone;
    static boolean filled;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("Login page");
            System.out.println("1. sign up");
            System.out.println("2. login");
            System.out.println("3. forget password");
            System.out.println("4. exit");
            System.out.print("Enter your Choice : ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> signup();
                case 2 -> login();
                case 3 -> forgetPassword();
                case 4 -> System.out.println("Thank you !");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 4);
    }

    public static void signup() {
        if (filled) {
            System.out.println("Account already Created");
            return;
        }
        System.out.println("Instruction : uid and password must contains atleast 5 numbers and maximum 9 numbers");
        System.out.print("Create Userid (Integer) : ");
        int temp = sc.nextInt();
        System.out.print("Enter your Phone Number : ");
        long p = sc.nextLong();
        if (p > 1000000000L && p < 10000000000L) {
            phone = p;
        } else {
            System.out.println("Invalid Phone Number");
            return;
        }
        System.out.print("Create Password (Integer) : ");
        int temp1 = sc.nextInt();
        System.out.print("Confirm Password (Integer) : ");
        int temp2 = sc.nextInt();
        if (((temp1 == temp2) && (temp1 > 9999 && temp1 < 1000000000)) && (temp > 9999 && temp < 1000000000)) {
            uid = temp;
            password = temp1;
            filled = true;
            System.out.println("User Account created Successfully");
        } else {
            System.out.println("Invalid UserId or Password. Unable to Create Account");
        }
    }

    public static void login() {
        System.out.print("Enter UserId (Integer) : ");
        int temp1 = sc.nextInt();
        System.out.print("Enter Password (Integer) : ");
        int temp2 = sc.nextInt();
        if (uid == temp1 && password == temp2) {
            System.out.println("Login Successfull");
            leetcode();
        } else {
            System.out.println("Invalid Credentials or Account Not Found");
        }
    }

    public static void forgetPassword() {
        System.out.print("Enter UserId (Integer) : ");
        int temp1 = sc.nextInt();
        if (temp1 != uid) {
            System.out.println("Unable to Find Account");
            return;
        }
        int otp = (int) (Math.random() * 9000) + 1000;
        System.out.println("Otp sent to Your Account : " + otp);
        int count = 1;
        do {
            System.out.print("Enter One time Password : ");
            int temp = sc.nextInt();
            if (count == 3) {
                System.out.println("Limit Exceed. Unable to create new Password");
                return;
            }
            if (temp != otp) {
                System.out.println("Invalid Otp. Try Again ! remaining limt : " + (3 - count));
                count++;
            } else {
                System.out.println("Otp Validation Success");
                break;
            }
        } while (true);
        System.out.print("Create New Password : ");
        int pass1 = sc.nextInt();
        System.out.print("Confirm New Password : ");
        int pass2 = sc.nextInt();
        if (pass1 == pass2 && (pass1 > 9999 && pass1 < 1000000000)) {
            password = pass1;
            System.out.println("New Password Created SucesFully");
        } else {
            System.out.println("Password MisMatch or Invalid Password. Unable to Create New Password");
        }
    }

    public static void leetcode() {
        int choice;
        do {
            System.out.println("Levels");
            System.out.println("1.Easy");
            System.out.println("2.Medium");
            System.out.println("3.Hard");
            System.out.println("4.Exit");
            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> easy();
                case 2 -> medium();
                case 3 -> hard();
                case 4 -> System.out.println("Thank You !");
                default -> System.out.println("Invalid Choice");
            }
        } while (choice != 4);
    }

    public static void easy() {
        int choice;
        do {
            System.out.println("Sums");
            System.out.println("1. Largest of Two Numbers");
            System.out.println("2. Even or Odd");
            System.out.println("3. Exit");
            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> largestOfTwo();
                case 2 -> evenOrOdd();
                case 3 -> System.out.println("Thank You !");
                default -> System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }

    public static void medium() {
        int choice;
        do {
            System.out.println("Sums");
            System.out.println("1. Factorial Of Number");
            System.out.println("2. Sum of N Natural Number");
            System.out.println("3. Exit");
            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> factorial();
                case 2 -> sumOfNumbers();
                case 3 -> System.out.println("Thank You !");
                default -> System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }

    public static void hard() {
        int choice;
        do {
            System.out.println("Sums");
            System.out.println("1. Prime Number");
            System.out.println("2. Palindrome");
            System.out.println("3. Exit");
            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> primeNumber();
                case 2 -> palindrome();
                case 3 -> System.out.println("Thank You !");
                default -> System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }

    // leetcode sums
    public static void largestOfTwo() {
        System.out.print("Enter the First Number : ");
        int n1 = sc.nextInt();
        System.out.print("Enter the Second Number : ");
        int n2 = sc.nextInt();
        System.out.println("The Largest Number is : " + ((n1 > n2) ? n1 : n2));
    }

    public static void evenOrOdd() {
        System.out.print("Enter the Number : ");
        int n = sc.nextInt();
        System.out.println((n % 2 == 0) ? "Even Number" : "Odd Number");
    }

    public static void factorial() {
        System.out.print("Enter the Number : ");
        int n = sc.nextInt();
        int fact = 1;
        for (int i = n; i >= 1; i--) {
            fact = fact * i;
        }
        System.out.println("Factorial of Number " + n + " is : " + fact);
    }

    public static void sumOfNumbers() {
        System.out.print("Enter the Number : ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = n; i >= 1; i--) {
            sum = sum + i;
        }
        System.out.println("Sum of Numbers is : " + sum);
    }

    public static void primeNumber() {
        System.out.print("Enter the Number : ");
        int n = sc.nextInt();
        if (n <= 1) {
            System.out.println("Not prime Number");
            return;
        }
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                System.out.println("Not a Prime Number");
                return;
            }
        }
        System.out.println("Prime Number");
    }

    public static void palindrome() {
        System.out.print("Enter the Number : ");
        int n = sc.nextInt();
        int org = n;
        int temp = 0;
        while (n != 0) {
            temp = temp * 10 + (n % 10);
            n = n / 10;
        }
        System.out.println(org == temp ? "Palindrome" : "Not a Palindrome");
    }
}
