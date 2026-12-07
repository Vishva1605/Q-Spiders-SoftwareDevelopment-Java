package com.practice.threads.creation;

public class Thread_Creation_2 implements Runnable{
    @Override
    public void run(){
        //User Defined Thread Task
        System.out.println("Hi I am "+Thread.currentThread().getName());
    }
    public static void main(String[] args) {
        Runnable r = new Thread_Creation_2();
        Thread t1 = new Thread(r,"John");
        Thread t2 = new Thread(r,"Dinga");
        t1.start();
        t2.start();
    }
}
