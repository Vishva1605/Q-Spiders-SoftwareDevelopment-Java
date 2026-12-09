package com.practice.threads.Practice_Part1;

public class Odd_and_Even_Numbers extends Thread{
    String s;
    public Odd_and_Even_Numbers(String s){
        this.s  = s;
    }
    @Override
    public void run(){
        int i = s.equalsIgnoreCase("odd")?1:2;
        while(i<=20){
            System.out.print(i+" ");
            i += 2;
        }
    }
    public static void main(String[] args) {
        Odd_and_Even_Numbers thread1 = new Odd_and_Even_Numbers("odd");
        Odd_and_Even_Numbers thread2 = new Odd_and_Even_Numbers("even");
        thread1.start();
        try {
            thread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        thread2.start();
    }
}
