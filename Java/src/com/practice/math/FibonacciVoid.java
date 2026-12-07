package com.practice.math;

public class FibonacciVoid {
    public static void main(String[] args) {
        int n = 5;
        fibonacci(n,0,1);
    }
    public static void fibonacci(int n,int a,int b){
        if(n==0) return;
        System.out.println(a);
        // int sum = a+b;
        // a = b;
        // b = sum;
        fibonacci(n-1, b, a+b);
    }
}
