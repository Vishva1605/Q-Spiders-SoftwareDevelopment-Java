package com.practice.strings;

public class CharacterTypeFrequency {
    public static void main(String[] args) {
        String s = "abIER$3#$4";
        findfreq(s);
    }
    static void findfreq(String s){
        int vow = 0;
        int con = 0;
        int sp  = 0;
        int digit = 0;
        for(char ch : s.toCharArray()){
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                vow++;
            }else if(ch>='a'&&ch<='z'||ch>='A'&&ch<='Z'){
                con++;
            }else if(ch>='0'&&ch<='9'){
                digit++;
            }else{
                sp++;
            }
        }
        System.out.println("Vow : "+vow+" |  Con : "+con+" |  Digits : "+digit+" | Spl : "+sp);
    }
}
