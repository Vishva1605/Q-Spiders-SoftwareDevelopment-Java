package com.practice.java8.non_static_method_reference;

public class Main1 {
    public static void main(String[] args) {
        Upper u = new Upper();
        UpperCase up = u :: convert;
        System.out.println(up.change("java"));
    }
}
@FunctionalInterface
interface UpperCase{
    abstract String change(String s);
}
class Upper{
    String convert(String s){
        return s.toUpperCase();
    }
}
