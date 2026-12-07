package com.practice.projects.flames;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static void main() throws InterruptedException {
        System.out.println("WELCOME TO FLAMES CALCULATOR");
        System.out.println("----------------------------------------------------------");
        System.out.print("Enter Your Name         : ");
        String name1 = sc.nextLine();
        System.out.print("Enter Your Partner Name : ");
        String name2 = sc.nextLine();
        System.out.println("----------------------------------------------------------");
        int[] arr = new int[26];
        for (char ch : name1.trim().toLowerCase().toCharArray()) {
            if (Character.isLetter(ch)) {
                arr[ch - 'a']++;
            }
        }
        for (char ch : name2.trim().toLowerCase().toCharArray()) {
            if (Character.isLetter(ch)) {
                if (arr[ch - 'a'] > 0) {
                    arr[ch - 'a']--;
                } else {
                    arr[ch - 'a']++;
                }
            }
        }
        int n = 0;
        for (int i = 0; i < 26; i++) {
            n += arr[i];
        }
        Thread.sleep(1000);
        System.out.println("N = " + n);
        Thread.sleep(500);
        System.out.print("PROCESSING");
        System.out.print(".");
        Thread.sleep(1000);
        System.out.print(".");
        Thread.sleep(1000);
        System.out.print(".\n");
        Thread.sleep(1000);
        System.out.println("----------------------------------------------------------");
        if (n == 0) {
            Thread.sleep(1000);
            System.out.println("SORRY! FLAMES NOT POSSIBLE. TRY WITH SOME OTHER NAMES OR USE YOUR NICKNAMES.");
            return;
        }
        char[] ch = {'F','L','A','M','E','S'};
        int count = 0;
        int prev = 0;
        while(true){
            Thread.sleep(1000);
            prev = calculation(n,prev,ch);
            if(count<5){
                strikeOut(prev);
            }else{
                System.out.println("----------------------------------------------------------");
                System.out.print("CONGRATULATIONS YOU ARE ");result(prev);
                System.out.println("----------------------------------------------------------");
                break;
            }
            ch[prev] = ' ';
            count++;
        }
    }
    public static int calculation(int n,int start,char[] ch){
        while(n!=0){
            start = start%ch.length;
            if(ch[start]!=' '){
                n--;
            }
            start++;
        }
        return start-1;
    }
    public static void strikeOut(int c){
        switch(c){
            case 0 ->{
                System.out.println("NOT FRIEND'S");
            }
            case 1 ->{
                System.out.println("NOT   LOVER'S");
            }
            case 2 ->{
                System.out.println("NOT AFFECTION");
            }
            case 3 ->{
                System.out.println("NOT MARRIED");
            }
            case 4 ->{
                System.out.println("NOT ENEMY'S");
            }
            case 5 ->{
                System.out.println("NOT SIBLING'S");
            }
        }
    }
    public static void result(int c){
        switch(c) {
            case 0 -> {
                System.out.println("FRIEND'S");
            }
            case 1 -> {
                System.out.println("LOVER'S");
            }
            case 2 -> {
                System.out.println("AFFECTION");
            }
            case 3 -> {
                System.out.println("MARRIED");
            }
            case 4 -> {
                System.out.println("ENEMY'S");
            }
            case 5 -> {
                System.out.println("SIBLING'S");
            }
        }
    }
}
