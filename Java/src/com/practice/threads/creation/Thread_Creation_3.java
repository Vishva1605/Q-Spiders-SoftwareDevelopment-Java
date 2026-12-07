package com.practice.threads.creation;

public class Thread_Creation_3 {
    public static void main(String[] args) {
        Thread t1 = new Thread(){
            //Here class unknown extends Thread{};
            @Override
            public void run(){
                System.out.println("Hi I am "+currentThread().getName());
            }
        };
        t1.setName("Chotta Bheem");
        t1.start();
//        new Thread(){
//            @Override
//            public void run(){
//                setName("Chutki");
//                System.out.println("Hi I am "+currentThread().getName());
//            }
//        }.start();
        Runnable r1 = new Runnable(){
            //Here class unknown implements Runnable
            @Override
            public void run(){
                System.out.println("Hi I am "+Thread.currentThread().getName());
            }
        };
        Thread t2 = new Thread(r1,"Laddu");
        t2.start();
        Thread t3 = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Hi I am "+Thread.currentThread().getName());
            }
        },"Angry Bird");
        t3.start();
    }
}
