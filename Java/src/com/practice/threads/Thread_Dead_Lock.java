package com.practice.threads;

public class Thread_Dead_Lock {
    static Object lockA = new Object();
    static Object lockB = new Object();
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
            synchronized (lockA){
                System.out.println(Thread.currentThread().getName()+" Holding Lock A");
                try {Thread.sleep(100);} catch (InterruptedException e) {throw new RuntimeException(e);}
                System.out.println(Thread.currentThread().getName()+" Waiting For Lock B");
                synchronized (lockB){
                    System.out.println(Thread.currentThread().getName()+" Locks");
                }
            }
        });
        Thread t2 = new Thread(()->{
            synchronized (lockB){
                System.out.println(Thread.currentThread().getName()+" Holding Lock B");
                try {Thread.sleep(100);} catch (InterruptedException e) {throw new RuntimeException(e);}
                System.out.println(Thread.currentThread().getName()+" Waiting For Lock A");
                synchronized (lockA){
                    System.out.println(Thread.currentThread().getName()+" Locks");
                }
            }
        });
        t1.start();
        t2.start();
    }
}
