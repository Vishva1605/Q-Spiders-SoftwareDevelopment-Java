package com.practice.projects.bank_accounts;

public class CurrentAccount implements Account{
    double balance = 1000;
    long accountNo;
    String name;
    long contact;
    public CurrentAccount(double balance,long accountNo,String name,long contact){
        this.balance = balance;
        this.accountNo = accountNo;
        this.name = name;
        this.contact = contact;
    }

    @Override
    public void deposit(double d) {
        if(d<0){
            System.out.println("UNABLE TO DEPOSIT. INVALID AMOUNT");
            return;
        }
        balance += d;
        System.out.println("AMOUNT ADDED SUCCESSFULLY. CURRENT BALANCE : RS."+balance);
    }

    @Override
    public void withdraw(double d) {
        if(d<0){
            System.out.println("UNABLE TO WITHDRAW. INVALID AMOUNT");
            return;
        }
        if(balance-d < 0){
            System.out.println("UNABLE TO WITHDRAW. INSUFFICIENT BALANCE");
            return;
        }
        balance -= d;
        System.out.println("AMOUNT WITHDRAW SUCCESSFULLY. CURRENT BALANCE : RS."+balance);
    }

    @Override
    public void checkBalance() {
        System.out.println("CURRENT BALANCE : RS."+balance);
    }
}
