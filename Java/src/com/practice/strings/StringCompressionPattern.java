package com.practice.strings;

public class StringCompressionPattern{
    public static void main(String[] args) {
        String s = "a3b12a4c3";
        print(s);
    }
    static void print(String s){
        int i=0;
        while(i<s.length()){
            int res = 0;
            int j=i+1;
            while(j<s.length() && Character.isDigit(s.charAt(j))){
                res = res * 10 + (s.charAt(j)-'0');
                j++;
            }
            while(res>0){
                System.out.print(s.charAt(i)+" ");
                res--;
            }
            i=j;
            System.out.println();
        }
    }
}