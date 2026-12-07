package com.practice.patterns;

public class TimerPattern {
    public static void main(String[] args) {
        int n = 11;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                // int range = Math.min(i,n-1-i);
                // if(j>=range&&j<n-range){

                // }
                if(j>=i&&j<n-i||j>=n-1-i&&j<=i){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
