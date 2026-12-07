package com.practice.strings;

public class SumOfDigitsInString {
    public static void main(String[] args) {
        String s = "Sy28e4d";
        System.out.println("Sum : "+findCount(s));
    }
    static int findCount(String s){
        int sum = 0;
        for(char ch : s.toCharArray()){
            if(ch>='0'&&ch<='9'){
                sum = sum + (ch-48);
            }
        }
        return sum;
    }
}
