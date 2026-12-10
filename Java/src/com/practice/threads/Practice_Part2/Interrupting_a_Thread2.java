package com.practice.threads.Practice_Part2;

public class Interrupting_a_Thread2 {
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
           while(!Thread.currentThread().isInterrupted()) {
               System.out.println("Running...");
           }
            System.out.println("Thread Has Been Interrupted");
        });
        t1.start();
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        t1.interrupt();
    }
}
