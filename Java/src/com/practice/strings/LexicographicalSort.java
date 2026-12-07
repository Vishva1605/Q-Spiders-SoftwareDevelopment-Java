package com.practice.strings;

import java.util.*;
public class LexicographicalSort {
 public static void main(String[] a){
    String[] str = {"53","1324","14","431","25461"};
    System.out.println(Arrays.toString(lexographicalOrder(str)));
 }
 static String[] lexographicalOrder(String[] s){
    for(int i=0;i<s.length-1;i++){
        for(int j=0;j<s.length-1-i;j++){
            if(s[j].compareTo(s[j+1])>0){
                String temp = s[j];
                s[j] = s[j+1];
                s[j+1] = temp;
            }
        }
    }
    return s;
 }
}
