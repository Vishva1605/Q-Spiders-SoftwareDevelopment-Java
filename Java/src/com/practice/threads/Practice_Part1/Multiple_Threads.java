package com.practice.threads.Practice_Part1;

public class Multiple_Threads {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(()->{for(int i=0;i<5;i++) System.out.println("Java");});
        Thread t2 = new Thread(()->{for(int i=0;i<5;i++) System.out.println("python");});
        Thread t3 = new Thread(()->{for(int i=0;i<5;i++) System.out.println("SQL");});
        t1.start();t1.join();
        t2.start();t2.join();
        t3.start();
    }
}
