package com.practice.threads.Practice_Part1;

public class Using_Join {
    public static void main(String[] args) {
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i=1;i<=5;i++){
                    System.out.print(i+" ");
                }
            }
        });
        Thread thread2 = new Thread(()->{
           for (int i=6;i<=10;i++){
               System.out.print(i+" ");
           }
        });
        thread1.start();
        try{
            thread1.join();
        } catch (InterruptedException e) {
            System.out.println("InterruptedException : "+e.getMessage());
        }
        thread2.start();
    }
}
