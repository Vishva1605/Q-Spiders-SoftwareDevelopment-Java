package com.practice.threads;

public class Thread_join extends Thread{
    public void runs(){
        for(int i=1;i<=5;i++){
            System.out.println(i+" x 5 = "+(i*5));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
//        Thread_join obj = new Thread_join();
//        obj.start();
//        obj.join();
        Runnable r = new Thread_join()::runs;
        r.run();
        Thread t = new Thread(new Thread_join()::runs);
        t.start();
        for(int i=1;i<=5;i++) {
            System.out.println(i + " x 6 = " + (i * 6));
            Thread.sleep(1000);
        }
//        Thread t1 = new Thread(()-> System.out.println(new Thread().getName()));
//        t1.start();
    }
}
