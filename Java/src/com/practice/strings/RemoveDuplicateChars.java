package com.practice.strings;

public class RemoveDuplicateChars {
    public static void main(String[] args) {
        String s= "Programming";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(s.indexOf(ch)==i){
                System.out.print(ch);
            }
        }
    }
}
