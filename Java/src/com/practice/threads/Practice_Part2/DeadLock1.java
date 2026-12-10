package com.practice.threads.Practice_Part2;

public class DeadLock1 {
    public static void main(String[] args) {
        Pen pen = new Pen();
        Paper paper = new Paper();
        /* DEAD LOCK HAPPENS HERE
        Thread t1 = new Thread(()->{
           synchronized (pen){
               pen.usingPen();
               try {
                   Thread.sleep(1000);
               } catch (InterruptedException e) {
                   Thread.currentThread().interrupt();
                   return;
               }
               System.out.println("Thread 0 is waiting for Paper");
               synchronized (paper){
                   paper.usingPaper();
               }
           }
        });
        Thread t2 = new Thread(()->{
           synchronized (paper){
               paper.usingPaper();
               try {
                   Thread.sleep(1000);
               } catch (InterruptedException e) {
                   Thread.currentThread().interrupt();
                   return;
               }
               System.out.println("Thread 1 is waiting for pen");
               synchronized (pen){
                   pen.usingPen();
               }
           }
        }); */
        //  TO AVOID DEADLOCK
        Thread t1 = new Thread(()->{
            synchronized (pen){
                pen.usingPen();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                System.out.println("Thread 0 is waiting for Paper");
                synchronized (paper){
                    paper.usingPaper();
                }
            }
        });
        Thread t2 = new Thread(()->{
            synchronized (pen){
                pen.usingPen();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                System.out.println("Thread 1 is waiting for pen");
                synchronized (paper){
                    paper.usingPaper();
                }
            }
        });
        t1.start();
        t2.start();
    }
}
class Pen{
    public void usingPen(){
        System.out.println(Thread.currentThread().getName()+" Using Pen");
    }
}
class Paper{
    public void usingPaper(){
        System.out.println(Thread.currentThread().getName()+" Using Paper");
    }
}