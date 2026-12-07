package com.practice.threads.exceptions;

public class SumOfNumbers extends Thread{
    int sum = 0;
    @Override
    public void run(){
        for(int i=0;i<10000;i++){
            sum++;
        }
        System.out.println("Total Sum = "+sum);
    }
    public static void main(String[] args) throws InterruptedException {
//        SumOfNumbers t1 = new SumOfNumbers();
//        SumOfNumbers t2 = new SumOfNumbers();
//        SumOfNumbers t3 = new SumOfNumbers();
        Thread t1 = new Thread();
        Thread t2 = new Thread();
        Thread t3 = new Thread();
        t1.start();
        t2.start();
        t3.start();
        Thread.sleep(1000);
    }
}
