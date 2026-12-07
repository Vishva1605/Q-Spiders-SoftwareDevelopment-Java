package com.practice.threads;

public class DaemonThreadDemo {
    //    int bal = 1000;
//
//    public void withdraw(int amount) {
//        try {
//            Thread.sleep(1000);
//            bal = bal - amount;
//            System.out.println(
//                    Thread.currentThread().getName()
//                            + " Withdraw: " + bal
//            );
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//    }
//
//    public static void main(String[] args) throws InterruptedException {
//        Main account = new Main();
//
//        Thread ram = new Thread(() -> account.withdraw(800), "Ram");
//        Thread sita = new Thread(() -> account.withdraw(800), "Sita");
//
//        ram.start();
//        Thread.sleep(1000);
//        sita.start();
//    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main Thread Stars");
        Thread t1 = new Thread(()->{
            int count=1;
            while(true){
                System.out.println(" Tabrez : "+count++);
            }
        });
        t1.setDaemon(true);
        t1.start();
        Thread.sleep(100);
        System.out.println("Main Thread Ends");
    }
}
