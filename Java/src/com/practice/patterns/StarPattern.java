package com.practice.patterns;

public class StarPattern {
    public static void main(String[] args){
        int n = 5;
        for(int i = 0; i < n;i++){
            for(int j = 0; j < n;j++){
                if((j==0&&i<=n/2)||(j==n-1 && i <=n/2)||(i-n/2 ==j)||((n-1))+n/2== i+j ){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print("\t");
            for(int j = 0; j < n;j++){
                if(i== 0 || i==n-1||j==n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print("\t");
            for(int j = 0; j < n;j++){
                if(i== 0 || i==n-1||(j== 0 && i<=n/2)||(j== n-1 && i >= n/2)||(i==n/2)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print("\t");
            for(int j = 0; j < n;j++){
                if(j== 0 || j==n-1||i==n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print("\t");
            for(int j = 0; j < n;j++){
                if((j== 0 && i <=n/2)||( j==n-1 && i <=n/2)||(i-n/2 == j)||(i+j ==(n-1)+n/2)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.print("\t");
            for(int j = 0; j < n;j++){
                if(i==n/2 || j==0 && i >n/2||j==n-1 && i >n/2|| (i+n/2 == j)||((n-1)-n/2 == i+j)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
