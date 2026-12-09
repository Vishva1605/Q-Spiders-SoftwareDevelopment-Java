package com.practice.threads.Practice_Part1;

public class Producer_Consumer_Problem{
    public static void main(String[] args) {
        Factory factory = new Factory();
        Thread producer = new Thread(()->{
            factory.produceProducts(2);
        });
        Thread consumer = new Thread(()->{
           factory.consumeProducts(2);
        });
        producer.start();
        consumer.start();
    }
}
class Factory{
    int products = 0;
    public synchronized void produceProducts(int products){
        this.products += products;
        System.out.println("Produced : "+products);
        System.out.println("Available Products : "+this.products);
        notify();
    }
    public synchronized void consumeProducts(int products){
        while(this.products<products){
            try {
                System.out.println("Consumer is waiting...");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        this.products -= products;

        System.out.println("Consumed : "+products);
        System.out.println("Available Products : "+this.products);
        notify();
    }
}