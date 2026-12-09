package com.practice.threads.Practice_Part1;

public class Using_Sleep {
    public static void main(String[] args) {
        Thread thread = new Thread(()->{
           for(int i=1;i<=5;i++){
               System.out.print(i+" ");
               try{
                   Thread.sleep(2000);
               }catch (InterruptedException e){
                   System.out.println("InterruptedException : "+e.getMessage());
               }
           }
        });
        thread.start();
    }
}
