package com.practice.patterns;

public class NamePattern1 {
    static int n = 7;
    static int start = 0;
    static int end = n;
    public static void main(String[] args) {
        for(int i=0;i<n;i++){
            // S
            for(int s=start;s<end;s++){
                if(i==0||(i<=n/2&&s==start)||i==n/2||(i>n/2&&s==end-1)||i==n-1){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            replace();
            // H
            for(int h=start;h<end;h++){
                if(h==start||i==n/2||h==end-1){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            replace();
            // Y
            for(int y=start;y<end;y++){
                if((i>n/2&&y==(start+end)/2)||(i<=n/2&&(y==start+i||y==end-1-i))){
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
            replace();
            // M
            for(int m=start;m<end;m++){
                if(m==start||m==end-1||((m==start+i||m==end-1-i)&&i<=n/2)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    public static void replace(){
        start = end;
        end = end + n;
        for(int s=0;s<n;s++){
            System.out.print("  ");
        }
        start = end;
        end = end + n;
    }
}
