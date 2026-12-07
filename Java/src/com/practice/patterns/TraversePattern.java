package com.practice.patterns;

import java.util.Arrays;

public class TraversePattern {
    public static void main(String[] args) {
        int[][] nums1 = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] nums2 = {{9,8,7},{6,5,4},{3,2,1}};
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums1[i].length;j++){
                int mul = 0;
                for(int k=0;k<nums2[i].length;k++){
                    mul += + nums1[i][k]*nums2[k][j];
                }
                System.out.print(mul+" ");
            }
            System.out.println();
        }
    }
}
