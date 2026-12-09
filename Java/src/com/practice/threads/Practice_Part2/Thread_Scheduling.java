package com.practice.threads.Practice_Part2;

public class Thread_Scheduling extends Thread{
    public static void main(String[] args) {
        Thread t1 = new Thread_Scheduling();
        Thread t2 = new Thread_Scheduling();
        t1.start();
        t1.yield();
        t2.start();
    }
    @Override
    public void run(){
        for (int i=1;i<=10;i++){
            System.out.println(i);
        }
    }
}
