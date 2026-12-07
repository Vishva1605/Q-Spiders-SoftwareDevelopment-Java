package com.practice.strings;

public class ReverseStringIgnoreSpecial {
    public static void main(String[] args) {
        String s = "hi@how#you";
        System.out.println(reverse(s));
    }
    static String reverse(String s){
        char[] ch = s.toCharArray();
        int i=0;
        int j=ch.length-1;
        while(i<j){
            if(ch[i]=='@'||ch[i]=='#'){
                i++;
            }else if(ch[j]=='@'||ch[j]=='#'){
                j--;
            }else{
                char temp = ch[i];
                ch[i] = ch[j];
                ch[j] = temp;
                i++;
                j--;
            }
        }
        return new String(ch);
    }
}
