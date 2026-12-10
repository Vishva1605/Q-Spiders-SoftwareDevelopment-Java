package com.practice.threads.Practice_Part2;

public class Deadlock_with_bank_accounts {
    public static void main(String[] args) {
        AccountA a = new AccountA();
        AccountB b = new AccountB();
        /* DEAD LOCK HAPPENS HERE
        Thread t1 = new Thread(()->{
           synchronized (a){
               System.out.println("Thread 1 hold lock a");
               try {
                   Thread.sleep(1000);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               System.out.println("Thread 1 is waiting for lock b");
               synchronized (b){
                   System.out.println("Thread 1 transfer money from a to b");
               }
           }
        });
        Thread t2 = new Thread(()->{
            synchronized (b){
                System.out.println("Thread 2 hold lock b");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Thread 2 is waiting for lock a");
                synchronized (a){
                    System.out.println("Thread 2 transfers money from lock b to a");
                }
            }
        }); */
        // TO AVOID DEADLOCK
        Thread t1 = new Thread(()->{
            synchronized (a){
                System.out.println("Thread 1 hold lock a");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Thread 1 is waiting for lock b");
                synchronized (b){
                    System.out.println("Thread 1 transfer money from a to b");
                }
            }
        });
        Thread t2 = new Thread(()->{
            synchronized (a){
                System.out.println("Thread 2 hold lock a");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Thread 2 is waiting for lock b");
                synchronized (b){
                    System.out.println("Thread 2 transfers money from lock a to b");
                }
            }
        });
        t1.start();
        t2.start();
    }
}
class AccountA{

}
class AccountB{

}
