package com.practice.interview.infosys;

import java.util.Scanner;

class Seats{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of couples   : ");
        int c = sc.nextInt();sc.nextLine();
        System.out.print("Enter the Number of Singles   : ");
        int s = sc.nextInt();sc.nextLine();
        System.out.print("Enter the Number of Seats/row : ");
        int r = sc.nextInt();sc.nextLine();
        System.out.println("Rows Needed : "+calculateRows(c,s,r));
    }
    public static long calculateRows(int c,int s,int r){
            if(c==0) return Math.round(s/(double)r);
            if(r%2==0){
                int total = c*2 + s;
                return (total+r)/r;
            }else{
                double couplesSitPerRow = r/2;
                long rowsOccupiedByCouples = Math.round(c/couplesSitPerRow);
                long totalSeats = rowsOccupiedByCouples*r;
                long remainingSeats = totalSeats - (c*2);
                while(s>remainingSeats){
                    s = (int)(s-remainingSeats);
                    rowsOccupiedByCouples++;
                }
                return rowsOccupiedByCouples;
            }
    }
}