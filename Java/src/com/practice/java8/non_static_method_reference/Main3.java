package com.practice.java8.non_static_method_reference;

public class Main3 {
    public static void main(String[] args) {
        Kandupudi obj = new StringUtility() :: findLength;
        System.out.println(obj.find("Motta Pakki"));
    }
}
class StringUtility{
    int findLength(String s){
        return s.length();
    }
}
@FunctionalInterface
interface Kandupudi{
    int find(String s);
}
