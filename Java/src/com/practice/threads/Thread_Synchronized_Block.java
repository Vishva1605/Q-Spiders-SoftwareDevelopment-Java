package com.practice.threads;

public class Thread_Synchronized_Block {
    public static void main(String[] args) throws InterruptedException {
        Counting c = new Counting();
        Thread t1 = new Thread(c::keepCounting);
        Thread t2 = new Thread(c::keepCounting);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(Counting.count);
    }
}
class Counting{
    static int count = 0;
    void keepCounting(){
        for(int i=0;i<10;i++){
            synchronized (this){
                count++;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
