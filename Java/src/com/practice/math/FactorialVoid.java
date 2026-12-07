package com.practice.math;

public class FactorialVoid {
    public static void main(String[] args) {
        int fact = 9;
        factorial(1,fact);
    }
    public static void factorial(int mul,int n){
        if(n==0){
            System.out.println(mul);
            return;
        }
        mul = mul*n;
        factorial(mul,n-1);
    }
}
