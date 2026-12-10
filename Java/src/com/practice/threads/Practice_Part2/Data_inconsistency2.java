package com.practice.threads.Practice_Part2;

public class Data_inconsistency2 implements Runnable{
    static Counter c = new Counter();
    @Override
    public void run(){
        for(int i=0;i<1000;i++){
            c.increment();
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Runnable r = new Data_inconsistency2();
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
        System.out.println("Data Inconsistency / Race Condition");
    }
}
class Counter{
    int count = 0;
    public void increment(){
        count++;
    }
}