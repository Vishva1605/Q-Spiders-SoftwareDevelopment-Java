package com.practice.arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String s = "Programming";
        removeDuplicate(s);
    }
    static void removeDuplicate(String s){
        char[] ch = s.toCharArray();
        for(char c : ch){
            if(s.indexOf(c)!=s.lastIndexOf(c)){
                ch[s.lastIndexOf(c)] = ' ';
            }
        }
        System.out.println(ch);
    }
}
