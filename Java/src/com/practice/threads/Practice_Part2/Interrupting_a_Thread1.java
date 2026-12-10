package com.practice.threads.Practice_Part2;

public class Interrupting_a_Thread1 {
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
            for(int i=1;i<=10;i++){
                System.out.println(i);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    System.out.println("Child Thread Interrupted");
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });
        t1.start();
        try {
            Thread.sleep(5000);
            t1.interrupt();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Main thread interrupted the child thread.");
    }
}
