package com.practice.threads.Practice_Part1;

public class Create_a_thread_using_runnable implements Runnable {
    @Override
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Java Programming");
        }
    }
    public static void main(String[] args) {
        Runnable r = new Create_a_thread_using_runnable();
        Thread thread = new Thread(r);
        thread.start();
    }
}
