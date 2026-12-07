package com.practice.threads;

public class Thread_wait_notify {
    public static void main(String[] args) {
        SharedBox box = new SharedBox();
        Thread producer = new Thread(()->{
            for(int i=1;i<=4;i++){
                try{
                    box.produce(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread consumer = new Thread(() -> {
            for(int i=1;i<=4;i++){
                try {
                    box.consume();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        producer.start();
        consumer.start();
    }
}
class SharedBox{
    int item;
    boolean hasItem = false;
    //Producer calls This
    synchronized void produce(int val) throws InterruptedException {
        while(hasItem){
            wait(); // waits if item not consumed yet
        }
        item = val;
        hasItem = true;
        System.out.println("Produced : "+item);
        notify(); // wakes up customer
    }
    //Customer calls This
    synchronized void consume() throws InterruptedException {
        while(!hasItem){
            wait(); //wait if no item available
        }
        hasItem = false;
        System.out.println("Consumed : "+item);
        notify(); //wakes up producer
    }
}
