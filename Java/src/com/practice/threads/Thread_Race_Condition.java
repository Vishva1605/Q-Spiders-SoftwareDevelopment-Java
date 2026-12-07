package com.practice.threads;

public class Thread_Race_Condition {
    public static void main(String[] args) {
        Bank b = new Bank();
        Thread ram = new Thread(()-> {
            try {
                b.withdraw(800);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        },"Ram");
        Thread sita = new Thread(() -> {
            try {
                b.withdraw(800);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        },"Sita");
        ram.start();
        sita.start();
    }
}
class Bank{
    int balance = 1000;
    void withdraw(int amount) throws InterruptedException {
        System.out.println(Thread.currentThread().getName()+" wants to withdraw amount Rs."+amount);
        if(balance-amount >= 0){
            Thread.sleep(1000);
            balance -= amount;
            System.out.println(Thread.currentThread().getName()+" Withdraws Rs."+amount+" Balance : "+balance);
        }else{
            System.out.println(Thread.currentThread().getName()+" Insuffient Balance");
        }
    }
}
