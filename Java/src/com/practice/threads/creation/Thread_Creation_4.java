package com.practice.threads.creation;

public class Thread_Creation_4 {
    public static void main(String[] args) {
        //Lamda expression
        //Here () denotes public void run()
        Runnable r1 = ()->{
            System.out.println("Hi I am "+Thread.currentThread().getName());
        };
        Runnable r2 = ()-> System.out.println("Hi I am "+Thread.currentThread().getName());
        Thread t1 = new Thread(r1,"Vishva");
        Thread t2 = new Thread(r2,"Shyam");
        t1.start();
        t2.start();

        //Lamda + Annonymous
        //Thread obj = new Thread(runnable,String);
        // 1
        Thread t3 = new Thread(()-> System.out.println("Hi I am "+Thread.currentThread().getName()),"Lalitha");
        t3.start();
        // 2
        new Thread(()-> System.out.println("Hi I am "+Thread.currentThread().getName()),"Srinivasan").start();

    }
}
