package com.practice.algorithms;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] nums = {9,7,8,0,1,2,4,3};
        System.out.println(Arrays.toString(bubbleSort(nums)));
    }
    public static int[] bubbleSort(int[] nums){
        int n = nums.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
        return nums;
    }
}
//output
//[0,1,2,3,4,7,8,9]