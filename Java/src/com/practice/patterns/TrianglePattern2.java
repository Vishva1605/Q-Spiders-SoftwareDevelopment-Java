package com.practice.patterns;

public class TrianglePattern2 {
    public static void main(String[] args) {
        int n=11;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i>=n/2){
                    int min = Math.min(i,n-1-i);
                    if(j>=min&&j<n-min){
                        System.out.print("  ");
                    }else{
                        System.out.print("* ");
                    }
                }else{
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
