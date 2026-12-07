package com.practice.strings;

public class ConsecutiveCharacterCount {
    public static void main(String[] args) {
        String s = "aaabbaac";
        consecutive(s);
    }
    static void consecutive(String s){
        int i=0;
        int j=1;
        while(i<s.length()){
            while(j<s.length()&&s.charAt(i)==s.charAt(j)){
                j++;
            }
            System.out.println(s.charAt(i)+" : "+(j-i));
            i=j;
            j++;
        }
    }
}
