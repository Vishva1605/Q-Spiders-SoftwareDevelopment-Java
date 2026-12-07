package com.practice.patterns;

public class Arrays2dPattern12{
    public static void main(String[] args){
        int n=9;
        int sum = 1;
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.printf("%-2d ",sum++);
            }
            System.out.println();
        }
    }
}