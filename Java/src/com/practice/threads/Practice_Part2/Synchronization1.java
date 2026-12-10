package com.practice.threads.Practice_Part2;

public class Synchronization1 implements Runnable{
    static Counting c = new Counting();
    @Override
    public void run(){
        for(int i=0;i<1000;i++){
            c.increment();
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Runnable r = new Synchronization1();
        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);
        Thread t3 = new Thread(r);
        Thread t4 = new Thread(r);
        Thread t5 = new Thread(r);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();

        System.out.println("Count : "+c.count);
    }
}
class Counting {
    int count = 0;
    public synchronized void increment(){
        count++;
    }
}