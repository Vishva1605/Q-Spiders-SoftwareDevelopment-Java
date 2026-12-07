package com.practice.threads.exceptions;

public class Interrupted_Exception {
    public static void main(String[] args) throws InterruptedException {
        int sum = 0;
        Thread t1 = new Thread(()->{
            for(int i=1;i<=5;i++){
                try{
                    System.out.println(i+" : "+Thread.currentThread().getName());
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Interrupted Exception Occurs");
                }
            }
        },"Dinga");
        Thread t2 = new Thread(()->{
            for(int i=1;i<=5;i++){
                try{
                    System.out.println(i+" : "+Thread.currentThread().getName());
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Interrupted Exception Occurs");
                }
            }
        },"Dingi");
        Thread t3 = new Thread(()->{
            for(int i=1;i<=5;i++){
                try{
                    System.out.println(i+" : "+Thread.currentThread().getName());
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Interrupted Exception Occurs");
                }
            }
        },"Dingo");
        Thread t4 = new Thread(()->{
            for(int i=1;i<=5;i++){
                try{
                    System.out.println(i+" : "+Thread.currentThread().getName());
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Interrupted Exception Occurs");
                }
            }
        },"Bingo");
        Thread t5 = new Thread(()->{
            for(int i=1;i<=5;i++){
                try{
                    System.out.println(i+" : "+Thread.currentThread().getName());
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Interrupted Exception Occurs");
                }
            }
        },"Jango");
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}
