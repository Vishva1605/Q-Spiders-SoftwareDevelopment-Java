package com.practice.patterns;

public class NamePattern2 {
    static int n=7;
    static int start=0;
    static int end=n;
    public static void main(String[] args) {
        for(int i=0;i<n;i++){
            //K
            for(int k=start;k<end;k++){
                if(k==(start+end)/2-1||(i<=n/2&&k==end-1-i)||(i>n/2&&k==start+i)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            replace();
            // A
            for(int a=start;a<end;a++){
                if(i==0||a==start||a==end-1||i==n/2){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    public static void replace(){
        start=end;
        end=end+n;
        for(int s=start;s<end;s++){
            System.out.print("  ");
        }
        start = end;
        end = end+n;
    }
}
