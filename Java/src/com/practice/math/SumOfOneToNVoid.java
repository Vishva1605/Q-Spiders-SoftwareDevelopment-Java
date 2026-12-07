package com.practice.math;

public class SumOfOneToNVoid {
    public static void main(String[] args) {
        int n = 5;
        sumOf(0,n,1);
    }
    public static void sumOf(int sum,int n,int i){
        if(i>n){
            System.out.println(sum);
            return;
        }
        sum = sum+i;
        sumOf(sum, n, i+1);
    }
}
