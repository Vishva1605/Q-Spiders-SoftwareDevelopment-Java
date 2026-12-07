package com.practice.threads;

public class Thread_Daemon {
    public static void main(String[] args) {
        System.out.println("Main Thread Starts");
        Thread t1 = new Thread(()->{
            int count = 0;
            while(true){
                System.out.println(count++);
            }
        });
        t1.setDaemon(true);
        t1.start();
        System.out.println("Main Thread Ends");
        //When main Thread ends daemon thread also ends and we have to set daemon before start that thread
    }
}
