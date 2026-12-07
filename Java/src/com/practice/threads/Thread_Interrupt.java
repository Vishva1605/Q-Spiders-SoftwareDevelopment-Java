package com.practice.threads;

public class Thread_Interrupt {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main Thread Starts");
        Thread t1 = new Thread(() -> {
            while(!Thread.currentThread().isInterrupted()){ // isInterrupted is by default false
                System.out.println("Java");
            }
        });
        t1.start();
        Thread.sleep(0,1); // 1 nano seconds
        t1.interrupt(); // when we use interrupt method it makes the isInterrupted true
        System.out.println("Main Thread Ends");
    }
}
