package com.practice.threads.Practice_Part1;

public class BankAccount extends Thread{
    int balance = 10000;
    public synchronized void withdraw(int amount) throws InterruptedException {
        Thread.sleep(500);
        if(balance>=amount){
            balance -= amount;
            System.out.println("Withdraw Successful");
        }else{
            System.out.println("Insufficient Balance");
        }
    }
    public static void main(String[] args) {
        BankAccount bank = new BankAccount();
        Thread t1 = new Thread(bank){
            public void run(){
                try {
                    bank.withdraw(7000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        Thread t2 = new Thread(bank){
            public void run(){
                try {
                    bank.withdraw(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        t1.start();
        t2.start();
    }
}
