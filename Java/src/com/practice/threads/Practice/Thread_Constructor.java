package com.practice.threads.Practice;

public class Thread_Constructor {
    public static void main(String[] args) {
        Runnable r = ()->{
            System.out.println(Thread.currentThread().getName());
        };
        Thread thread = new Thread(r);
        thread.setName("MyJavaThread");
        thread.start();
    }
}
