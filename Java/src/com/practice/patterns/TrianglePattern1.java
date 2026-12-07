package com.practice.patterns;

public class TrianglePattern1{
    public static void main(String[] args){
        int n=11;
        for(int i=0;i<=n/2;i++){
            for(int j=0;j<=n/2-i;j++){
                System.out.print("* ");
            }
            for(int k=0;k<2*i;k++){
                System.out.print("  ");
            }
            for(int j=n/2;j<n-i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=n/2+1;i<=n;i++){
            int index = i-n/2;
            for(int j=0;j<index;j++){
                System.out.print("* ");
            }
            for(int k=index;k<=n-index;k++){
                System.out.print("  ");
            }
            for(int j=n-index;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}