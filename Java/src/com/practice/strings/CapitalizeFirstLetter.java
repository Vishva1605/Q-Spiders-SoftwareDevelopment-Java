package com.practice.strings;

public class CapitalizeFirstLetter {
    public static void main(String[] args) {
        String s = "tabrez Sql Java python";
        capitalFirst(s);
    }
    static void capitalFirst(String s){
        s = s.trim();
        char[] chars = s.toCharArray();
        for(int i=0;i<chars.length;i++){
            if(i==0||s.charAt(i-1)==' '){
                chars[i] = (char)(s.charAt(i)<='a'?s.charAt(i)+32:s.charAt(i)-32);
            }
        }
        System.out.println(chars);
    }
}
