package com.practice.arrays;

import java.util.Arrays;

public class RemoveDuplicatesInPlace {
    public static void main(String[] args) {
        int[] nums = {8, 7, 9, 8, 7, 2, 2};
        System.out.println(Arrays.toString(removeDuplicate(nums)));
    }
    public static int[] removeDuplicate(int[] nums){
        int n = nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    for(int k=j;k<n-1;k++){
                        nums[k] = nums[k+1];
                    }
                    n--;
                    j--;
                }
            }
        }
        return Arrays.copyOf(nums,n);
    }
}
