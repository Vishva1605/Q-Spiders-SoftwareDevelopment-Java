package com.practice.threads;

public class Thread_yield {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            for(int i=1;i<=10;i++){
                System.out.println("5 x "+i+" = "+(i*5));
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        });
        Thread t2 = new Thread(() -> {
            for(int i=1;i<=10;i++){
                System.out.println("10 x "+i+" = "+(i*10));
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        });
        t1.start();
        t1.setPriority(1);
        t1.yield();
        t2.start();
        //by default every thread has a priority of 5 to without set priotity thread yield doesn't make any sense
        //yield is used just to inform the thread sheduler that this thread is ready to wait.
    }
}
