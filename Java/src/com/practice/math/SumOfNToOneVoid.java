package com.practice.math;

public class SumOfNToOneVoid {
    public static void main(String[] args) {
        int n = 5;
        sumOf(0,n);
    }
    public static void sumOf(int sum,int n){
        if(n==0){
            System.out.println(sum);
            return;
        }
        sum = sum+n;
        sumOf(sum,n-1);
    }
}
