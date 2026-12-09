package com.practice.threads.Practice_Part1;

public class Two_Threads {
    public static void main(String[] args) {
        Thread thread1 = new Thread(()->{for(int i=1;i<=10;i++) System.out.print(i+" ");});
        Thread thread2 = new Thread(()->{for(int i=10;i>=1;i--) System.out.print(i+" ");});
        thread1.start();
        thread2.start();
    }
}
