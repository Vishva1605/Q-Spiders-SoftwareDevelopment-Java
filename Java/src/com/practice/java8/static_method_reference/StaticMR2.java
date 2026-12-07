package com.practice.java8.static_method_reference;

@FunctionalInterface
interface OddOrEven{
    boolean check(int n);
}
class B {
    static boolean checkPannu(int n){
        return n%2==0;
    }
}
public class StaticMR2 {
    public static void main(String[] args) {
        OddOrEven obj = B::checkPannu;
        if(obj.check(5)){
            System.out.println("EVEN");
        }else{
            System.out.println("ODD");
        }
    }
}
