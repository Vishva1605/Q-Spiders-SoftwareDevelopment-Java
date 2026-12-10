package com.practice.threads.Practice_Part2;

public class Synchronization2 {
    public static void main(String[] args) {
        TicketBooking book = new TicketBooking();
        Thread t1  = new Thread(()->book.bookTickets(4));
        Thread t2  = new Thread(()->book.bookTickets(4));
        Thread t3  = new Thread(()->book.bookTickets(4));
        t1.start();
        t2.start();
        t3.start();
    }
}
class TicketBooking{
    int tickets = 10;
    public void bookTickets(int seats) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        synchronized (this){
            if(tickets>=seats){
                tickets -= seats;
                System.out.println(Thread.currentThread().getName()+" booked "+seats+" tickets.");
            }else{
                System.out.println("Tickets are sold out");
            }
        }
    }
}
