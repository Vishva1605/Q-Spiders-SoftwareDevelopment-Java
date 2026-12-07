package com.practice.threads;

public class Thread_Synchronized {
    synchronized public static void printTable(){
        try {Thread.sleep(1000);} catch (InterruptedException e) {System.out.println(e.getMessage());}
        for (int i=1;i<=5;i++){
            System.out.println("5 x "+i+" = "+(i*5));
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(Thread_Synchronized::printTable);
        Thread t2 = new Thread(Thread_Synchronized::printTable);
        Thread t3 = new Thread(Thread_Synchronized::printTable);
        Thread t4 = new Thread(Thread_Synchronized::printTable);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
