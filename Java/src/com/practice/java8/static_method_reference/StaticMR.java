package com.practice.java8.static_method_reference;

@FunctionalInterface
interface Calculate {
    int operation(int n);
}
class A {
    static int square(int n){
        return n*n;
    }
}
public class StaticMR {
    public static void main(String[] args) {
        Calculate c = A :: square;
        System.out.println(c.operation(5));
    }
}
