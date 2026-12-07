package com.practice.strings;

public class RotationPalindrome{
    public static void main(String[] args) {
        String s = "abcd";
        roationPrime(s);
    }
    static void roationPrime(String s){
        int n = s.length();
        while(n>0){
            s = s.substring(1)+s.charAt(0);
            if(isPalindrome(s)){
                System.out.println("True");
                return;
            }
            n--;
        }
        System.out.println("false");
    }
    static boolean isPalindrome(String s){
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;j--;
        }
        return true;
    }
}
//false for (abcd)
//true for (bbaaa)