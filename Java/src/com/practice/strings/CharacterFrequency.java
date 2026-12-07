package com.practice.strings;

import java.util.Arrays;

public class CharacterFrequency {
    public static void main(String[] args) {
        String s = "hello";
        System.out.println(Arrays.toString(frequency(s)));
    }
    public static String[] frequency(String s){
        s = s.toLowerCase();
        int[] arr = new int[26];
        int count = 0;
        for(char ch : s.toCharArray()){
            if(arr[ch-'a']==0){
                count++;
            }
            arr[ch-'a']++;
        }
        String[] freq = new String[count];
        boolean[] filled = new boolean[26];
        count = 0;
        for(char ch : s.toCharArray()){
            String str = ch+" = "+arr[ch-'a'];
            if(!filled[ch-'a']){
               freq[count++] = str;
            filled[ch-'a'] = true;
            }
        }
        return freq;
    }
}
