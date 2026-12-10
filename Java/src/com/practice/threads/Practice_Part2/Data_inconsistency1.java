package com.practice.threads.Practice_Part2;

public class Data_inconsistency1 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount bank = new BankAccount();
        Thread t1 = new Thread(()->{
            for(int i=1;i<=1000;i++){
                bank.deposit(5000);
            }
        });
        Thread t2 = new Thread(()->{
            for(int i=1;i<=1000;i++){
                bank.withdraw(7000);
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        bank.displayBalance();
        System.out.println("This is called as Race Condition");
    }
}
class BankAccount{
    int balance = 10_000;
    public void deposit(int amount) {
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        balance += amount;
    }
    public void withdraw(int amount) {
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        balance -= amount;
    }
    public void displayBalance(){
        System.out.println("Available Balance : "+balance);
    }
}
