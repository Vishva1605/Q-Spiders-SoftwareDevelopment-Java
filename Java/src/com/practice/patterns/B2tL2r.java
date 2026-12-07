package com.practice.patterns;

import java.util.*;

public class B2tL2r {
    public static void main(String[] args) throws Exception {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        //inputs 
        for(int i=arr.length-1;i>=0;i--){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
                Thread.sleep(500);
            }
            System.out.println();
        }
    }
}
