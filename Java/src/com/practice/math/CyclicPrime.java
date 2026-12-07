package com.practice.math;

public class CyclicPrime {
    public static void main(String[] args) {
        String s = "1193";
        System.out.println(isCyclicPrime(s));
    }
    static boolean isCyclicPrime(String s){    
        int n = s.length();
        while(n!=0){
            s = s.substring(1)+s.charAt(0);
            int num = Integer.parseInt(s);
            if(!isPrime(num)){
                return false;
            }
            n--;
        }
        return true;
    }
    static boolean isPrime(int num){
        if(num<2){
            return false;
        }
        for(int i=2;i*i<=num;i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
}
