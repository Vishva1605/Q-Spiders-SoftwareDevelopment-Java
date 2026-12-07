package com.practice.strings;

public class CustomStringSort {
    public static void main(String[] args) {
        String s = "azEBbDZyNM";
        System.out.println("OutPut : "+sort(s));
    }
    static String sort(String s){
        int[] arr = new int[58];
        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray()){
            arr[ch-'A']++;
        }
        int j=0;
        int k=32;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='A'&&s.charAt(i)<='Z'){
                while(j<26 && arr[j]==0){
                    j++;
                }
                while(arr[j]>0){
                    char ch = (char)(j+'A');
                    sb.append(ch);
                    arr[j]--;
                }
            }else{
                while(k<58 && arr[k]==0){
                    k++;
                }
                while(arr[k]>0){
                    char ch = (char)(k+'A');
                    sb.append(ch);
                    arr[k]--;
                }
            }
        }
        return sb.toString();
    }
}
//OutPut : abBDyEMzNZ