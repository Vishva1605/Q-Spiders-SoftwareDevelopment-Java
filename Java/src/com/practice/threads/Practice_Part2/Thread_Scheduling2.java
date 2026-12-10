package com.practice.threads.Practice_Part2;

public class Thread_Scheduling2 {
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
            System.out.println("Java");
            Thread.yield();
        });
        Thread t2 = new Thread(()->{
            System.out.println("Python");
            Thread.yield();
        });
        Thread t3 = new Thread(()->{
            System.out.println("SQL");
            Thread.yield();
        });
        t1.start();
        t2.start();
        t3.start();
    }
}
