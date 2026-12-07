package com.practice.math;

public class FactorialReturn {
    public static void main(String[] args) {
        int n = 5;
        System.out.println(facto(5));
    }
    public static int facto(int n){
        if(n==0||n==1){
            return 1;
        }
        return n*facto(n-1);
    }
}
