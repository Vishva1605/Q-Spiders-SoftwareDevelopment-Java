package com.practice.java8.static_method_reference;

@FunctionalInterface
interface Maximum{
    public abstract int find(int a,int b);
}
class C{
    static int max(int a,int b){
        return Math.max(a, b);
    }
}
public class StaticMR3 {
    public static void main(String[] args) {
        Maximum m = C :: max;
        System.out.println(m.find(7,9));
    }
}
