package com.practice.threads.Practice_Part1;

public class Create_a_thread_using_lambda_expression {
    public static void main(String[] args) {
        Thread thread = new Thread(()->{
            for(int i=2;i<=20;i+=2){
                System.out.print(i+" ");
            }
        });
        thread.start();
    }
}
