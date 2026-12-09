package com.practice.threads.Practice_Part1;

public class TicketBooking extends Thread{
    MovieBooking booking;
    int seats;
    TicketBooking(MovieBooking booking,int seats){
        this.booking = booking;
        this.seats = seats;
    }
    public static void main(String[] args) {
        MovieBooking booking = new MovieBooking();
        TicketBooking t1 = new TicketBooking(booking,2);
        TicketBooking t2 = new TicketBooking(booking,2);
        TicketBooking t3 = new TicketBooking(booking,2);
        t1.start();
        t2.start();;
        t3.start();
    }
    @Override
    public void run(){
        booking.bookTickets(seats);
    }
}
class MovieBooking{
    int tickets = 5;
    public synchronized void bookTickets(int seats){
        System.out.println(Thread.currentThread().getName()+" Tries to Book Tickets");
        if(tickets>=seats){
//            try {
//                Thread.sleep(500);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            } // Race Condition
            tickets -= seats;
            System.out.println("Seats Booked for "+Thread.currentThread().getName());
        }else{
            System.out.println("Seats Not Available for "+Thread.currentThread().getName());
        }
    }
}
