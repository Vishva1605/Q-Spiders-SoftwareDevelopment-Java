package com.practice.patterns;

public class AkshayaNamePattern {
    public static void main(String[] args) {
        int n = 5;
        for(int i=0;i<n;i++){
            //A
            for(int j=0;j<n;j++){
                if(i==j-n/2||i+j==n-1-n/2||i==n/2||(j==0||j==n-1)&&i>n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            // K
            for(int j=0;j<n;j++){
                if(j==n/2-1||(i==j||i+j==n-1)&&j>=n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            // S
            for(int j=0;j<n;j++){
                if(i==0||i==n-1||i==n/2||(j==0&&i<n/2)||(j==n-1&&i>n/2)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            // H
            for(int j=0;j<n;j++){
                if(j==0||j==n-1||i==n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            //A
            for(int j=0;j<n;j++){
                if(i==j-n/2||i+j==n-1-n/2||i==n/2||(j==0||j==n-1)&&i>n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            // y
            for(int j=0;j<n;j++){
                if(i+j==n-1||(i==j&&i<=n/2)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            //A
            for(int j=0;j<n;j++){
                if(i==j-n/2||i+j==n-1-n/2||i==n/2||(j==0||j==n-1)&&i>n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print("\t\t");
            // P
            for(int j=0;j<n;j++){
                if(j==0||i==0||i==n/2||(j==n-1&&i<n/2)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            // R
            for(int j=0;j<n;j++){
                if(j==0||(i==0||i==n/2)&&j<=n/2||(j==n/2+1&&i<=n/2)||i==j+n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            // I
            for(int j=0;j<n;j++){
                if(i==0||i==n-1||j==n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            // y
            for(int j=0;j<n;j++){
                if(i+j==n-1||(i==j&&i<=n/2)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            //A
            for(int j=0;j<n;j++){
                if(i==j-n/2||i+j==n-1-n/2||i==n/2||(j==0||j==n-1)&&i>n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
