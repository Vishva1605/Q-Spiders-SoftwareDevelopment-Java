package com.practice.patterns;

public class Arrays2dPattern7 {
    public static void main(String[] args) {
        int n=5;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(j%2+" ");
            }
            System.out.println();
        }
    }
}
