package com.practice.threads.Practice_Part1;

public class Create_a_thread_using_the_Thread_class extends Thread{
    @Override
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args) {
            Create_a_thread_using_the_Thread_class thread = new Create_a_thread_using_the_Thread_class();
            thread.start();
    }
}
