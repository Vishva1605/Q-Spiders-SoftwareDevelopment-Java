package com.practice.threads.Practice_Part2;

public class Thread_Scheduling1 {
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
            for(int i=1;i<=10;i++){
                System.out.println(i);
                Thread.yield();
            }
        });
        Thread t2 = new Thread(()->{
           for(int i=11;i<=20;i++){
               System.out.println(i);
           }
        });
        t1.start();
        t2.start();
    }
}
