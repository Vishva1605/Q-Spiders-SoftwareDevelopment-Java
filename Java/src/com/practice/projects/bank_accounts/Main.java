package com.practice.projects.bank_accounts;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Account[] acc = new Account[4];
        Bank b = new Bank("BHUVANAGIRI", "INDB000899", acc);
        System.out.println("WELCOME TO BANK");
        boolean exit = false;
        do {
            System.out.println("\nSERVICES");
            System.out.println("------------------------------");
            System.out.println(" 1 | ADD ACCOUNT");
            System.out.println(" 2 | SEARCH ACCOUNT");
            System.out.println(" 3 | DELETE ACCOUNT");
            System.out.println(" 4 | DISPLAY SAVING ACCOUNT");
            System.out.println(" 5 | DISPLAY CURRENT ACCOUNT");
            System.out.println(" 6 | DETAILS OF BANK");
            System.out.println(" 7 | SORT BY ACCOUNT");
            System.out.println(" 8 | DEPOSIT IN ACCOUNT");
            System.out.println(" 9 | WITHDRAW FROM ACCOUNT");
            System.out.println("10 | CHECK BALANCE");
            System.out.println("11 | EXIT");
            System.out.println("------------------------------");
            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> {
                    if (!b.isAccountAvailable()) {
                        System.out.println("ACCOUNTS ARE FILLED. CANT ABLE TO ADD ACCOUNTS.");
                        break;
                    }
                    int n = accountMenu();
                    switch (n) {
                        case 1 -> {
                            System.out.print("Enter Your Name    : ");
                            String name = sc.nextLine();
                            System.out.print("Enter Your Contact : ");
                            long contact = sc.nextLong();
                            sc.nextLine();
                            if (b.savingCheck(contact)) {
                                break;
                            }
                            long accountNo = (long) (Math.random() * 9_000_000_000L) + 1_000_000_000L;
                            double balance = 0.0;
                            System.out.println("\nSAVING ACCOUNT DETAILS");
                            System.out.println("------------------------");
                            System.out.println(" 1 | NAME       : " + name);
                            System.out.println(" 2 | CONTACT    : " + contact);
                            System.out.println(" 3 | ACCOUNT No : " + accountNo);
                            System.out.println(" 4 | BALANCE    : " + balance);
                            System.out.println("------------------------");
                            b.addAccount(new SavingAccount(balance, accountNo, name, contact));
                        }
                        case 2 -> {
                            System.out.print("Enter Your Name    : ");
                            String name = sc.nextLine();
                            System.out.print("Enter Your Contact : ");
                            long contact = sc.nextLong();
                            sc.nextLine();
                            if (b.currentCheck(contact)) {
                                break;
                            }
                            long accountNo = (long) (Math.random() * 9_000_000_000L) + 1_000_000_000L;
                            double balance = 1000;
                            System.out.println("\nCURRENT ACCOUNT DETAILS");
                            System.out.println("------------------------");
                            System.out.println(" 1 | NAME       : " + name);
                            System.out.println(" 2 | CONTACT    : " + contact);
                            System.out.println(" 3 | ACCOUNT No : " + accountNo);
                            System.out.println(" 4 | BALANCE    : " + balance);
                            System.out.println("------------------------");
                            b.addAccount(new CurrentAccount(balance,accountNo, name, contact));
                        }
                        case 3 -> System.out.println("EXIT FROM ADD ACCOUNT");
                        default -> System.out.println("INVALID CHOICE");
                    }
                }
                case 2 -> {
                    if(b.accountIsEmpty()){
                        System.out.println("ACCOUNT LIST IS EMPTY CANNOT ABLE TO SEARCH ACCOUNT");
                        break;
                    }
                    System.out.print("Enter Your Contact : ");
                    long contact = sc.nextLong();
                    sc.nextLine();
                    b.searchAccount(contact);
                }
                case 3 -> {
                    if(b.accountIsEmpty()){
                        System.out.println("ACCOUNT LIST IS EMPTY CANNOT ABLE TO DELETE ACCOUNT");
                        break;
                    }
                    System.out.print("Enter Your Contact : ");
                    long contact = sc.nextLong();
                    sc.nextLine();
                    b.deleteAccount(contact);
                }
                case 4 -> b.displaySavingsAccount();
                case 5 -> b.displayCurrentAccount();
                case 6 -> b.displayBankDetails();
                case 7 -> b.displayAccountBySort();
                case 8 -> {
                    if(b.accountIsEmpty()){
                        System.out.println("ACCOUNT LIST IS EMPTY CANNOT ABLE TO DEPOSIT");
                        break;
                    }
                    System.out.print("Enter Your Contact : ");
                    long contact = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Enter Amount : ");
                    int amount = sc.nextInt();
                    sc.nextLine();
                    b.depositIntoAccount(contact,amount);
                }
                case 9 -> {
                    if(b.accountIsEmpty()){
                        System.out.println("ACCOUNT LIST IS EMPTY CANNOT ABLE TO WITHDRAW");
                        break;
                    }
                    System.out.print("Enter Your Contact : ");
                    long contact = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Enter Amount : ");
                    int amount = sc.nextInt();
                    sc.nextLine();
                    b.withdrawFromAccount(contact,amount);
                }
                case 10 -> {
                    if(b.accountIsEmpty()){
                        System.out.println("ACCOUNT LIST IS EMPTY CANNOT ABLE TO CHECK BALANCE");
                        break;
                    }
                    System.out.print("Enter Your Contact : ");
                    long contact = sc.nextLong();
                    sc.nextLine();
                    b.checkBalanceInAccount(contact);
                }
                case 11 -> exit = true;
            }
        } while (!exit);
        System.out.println("Thank You !");
    }

    public static int accountMenu() {
        System.out.println("ACCOUNTS");
        System.out.println("--------------------");
        System.out.println(" 1 | SAVING ACCOUNT");
        System.out.println(" 2 | CURRENT ACCOUNT");
        System.out.println(" 3 | EXIT");
        System.out.println("--------------------");
        System.out.print("Enter Your Choice : ");
        int n = sc.nextInt();
        sc.nextLine();
        return n;
    }
}
