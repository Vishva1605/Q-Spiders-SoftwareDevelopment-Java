package com.practice.math;


public class FactorialStatic {
    static int fact = 1;
    public static void main(String[] args) {
        int n=5;
        System.out.println(factorial(n));
    }
    public static int factorial(int n){
        if(n==0){
            return fact;
        }
        fact = fact * n;
        return factorial(n-1);
    }
}
