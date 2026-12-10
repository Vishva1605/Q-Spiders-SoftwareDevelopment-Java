package com.practice.threads.Practice_Part2;

public class Daemon_Thread1 {
    public static void main(String[] args) {
        Thread user = new Thread(()->{
            for(int i=0;i<5;i++){
                System.out.println("User Thread");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread daemon = new Thread(()->{
            while(true){
                System.out.println("Daemon Thread");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        daemon.setDaemon(true);
        user.start();
        daemon.start();
        System.out.println("Main Thread Ends Here");
    }
}
