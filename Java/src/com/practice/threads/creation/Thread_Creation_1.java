package com.practice.threads.creation;

public class Thread_Creation_1 extends Thread{
    @Override
    public void run(){
        System.out.println("Hi I am "+currentThread().getName());
    }
    public static void main(String[] args) {
        Thread_Creation_1 t1 = new Thread_Creation_1();
        Thread_Creation_1 t2 = new Thread_Creation_1();
        Thread_Creation_1 t3 = new Thread_Creation_1();
        Thread_Creation_1 t4 = new Thread_Creation_1();
        t1.setName("Ram");
        t2.setName("Sita");
        t3.setName("Dinga");
        t4.setName("Dingi");
        t1.start(); // Runnable Stage (Internally calls run())
        t2.start();
        t3.start();
        t4.start();
    }
}
