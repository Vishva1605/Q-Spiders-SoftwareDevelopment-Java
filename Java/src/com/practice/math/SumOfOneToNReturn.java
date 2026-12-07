package com.practice.math;

public class SumOfOneToNReturn {
    public static void main(String[] args) {
        int n = 10;
        System.out.println(sumOf(n,1));
    }
    public static int sumOf(int n,int i){
        if(i==n){
            return i;
        }
        return i + sumOf(n,i+1);
    }
}
